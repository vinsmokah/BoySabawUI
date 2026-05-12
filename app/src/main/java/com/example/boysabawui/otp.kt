package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.animation.AnimationUtils
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivityOtpBinding

class OtpActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOtpBinding
    private lateinit var otpFields: List<EditText>
    private var countDownTimer: CountDownTimer? = null
    private var canResend = false

    // Demo OTP
    private val DEMO_OTP = "123456"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOtpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val email = intent.getStringExtra("EMAIL") ?: ""

        // Animations
        val fadeInDown = AnimationUtils.loadAnimation(this, R.anim.fade_in_down)
        val bounceIn   = AnimationUtils.loadAnimation(this, R.anim.bounce_in)
        binding.tvTitle.startAnimation(fadeInDown)
        binding.layoutOtp.startAnimation(bounceIn)
        binding.btnConfirmOtp.startAnimation(AnimationUtils.loadAnimation(this,
            R.anim.fade_in_up))

        otpFields = listOf(
            binding.etOtp1, binding.etOtp2, binding.etOtp3,
            binding.etOtp4, binding.etOtp5, binding.etOtp6
        )

        setupOtpFields()
        startResendTimer()

        binding.tvResend.setOnClickListener {
            if (canResend) {
                Toast.makeText(this, "OTP resent! (Demo: $DEMO_OTP)",
                    Toast.LENGTH_LONG).show()
                canResend = false
                startResendTimer()
                otpFields.forEach { it.text?.clear() }
                otpFields[0].requestFocus()
            }
        }

        binding.btnConfirmOtp.setOnClickListener {
            val otp = otpFields.joinToString("") { it.text.toString() }
            when {
                otp.length < 6 -> {
                    Toast.makeText(this, "Enter all 6 digits", Toast.LENGTH_SHORT).show()
                    shakeFields()
                }
                otp != DEMO_OTP -> {
                    Toast.makeText(this, "Invalid OTP. Try: $DEMO_OTP",
                        Toast.LENGTH_SHORT).show()
                    shakeFields()
                }
                else -> {
                    startActivity(Intent(this, CongratulationsActivity::class.java))
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
                    finish()
                }
            }
        }
    }

    private fun setupOtpFields() {
        for (i in otpFields.indices) {
            otpFields[i].addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && i < otpFields.size - 1) {
                        otpFields[i + 1].requestFocus()
                    }
                    // Auto confirm when all filled
                    val otp = otpFields.joinToString("") { it.text.toString() }
                    if (otp.length == 6) {
                        binding.btnConfirmOtp.performClick()
                    }
                }
            })

            otpFields[i].setOnKeyListener { _, keyCode, event ->
                if (keyCode == KeyEvent.KEYCODE_DEL &&
                    event.action == KeyEvent.ACTION_DOWN &&
                    otpFields[i].text.isEmpty() && i > 0) {
                    otpFields[i - 1].requestFocus()
                    otpFields[i - 1].text?.clear()
                    true
                } else false
            }
        }
        otpFields[0].requestFocus()
    }

    private fun startResendTimer() {
        binding.tvResend.setTextColor(
            android.graphics.Color.parseColor("#AAAAAA"))
        binding.tvResend.text = "Resend code (60s)"

        countDownTimer = object : CountDownTimer(60000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                binding.tvResend.text =
                    "Resend code (${millisUntilFinished / 1000}s)"
            }
            override fun onFinish() {
                canResend = true
                binding.tvResend.text = "Resend code"
                binding.tvResend.setTextColor(
                    android.graphics.Color.parseColor("#4CAF78"))
            }
        }.start()
    }

    private fun shakeFields() {
        val shake = AnimationUtils.loadAnimation(this,
            android.R.anim.cycle_interpolator)
        binding.layoutOtp.startAnimation(shake)
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }
}