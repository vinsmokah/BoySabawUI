package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivityCreateAccountBinding

class CreateAccountActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCreateAccountBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCreateAccountBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Animations
        val logoIntro = AnimationUtils.loadAnimation(this, R.anim.logo_intro)
        binding.imgLogo.startAnimation(logoIntro)

        binding.btnCreateAccount.setOnClickListener {
            val email    = binding.etEmail.text.toString().trim()
            val phone    = binding.etPhone.text.toString().trim()
            val confirm  = binding.etConfirmPassword.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            // Reset errors
            binding.tilEmail.error           = null
            binding.tilPhone.error           = null
            binding.tilConfirmPassword.error = null
            binding.tilPassword.error        = null
            binding.tvError.text             = ""

            when {
                email.isEmpty() -> {
                    binding.tilEmail.error = "Email is required"
                }
                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    binding.tilEmail.error = "Enter a valid email"
                }
                phone.isEmpty() -> {
                    binding.tilPhone.error = "Phone is required"
                }
                password.isEmpty() -> {
                    binding.tilPassword.error = "Password is required"
                }
                password.length < 6 -> {
                    binding.tilPassword.error = "At least 6 characters"
                }
                confirm != password -> {
                    binding.tilConfirmPassword.error = "Passwords do not match"
                    binding.tvError.text = "Passwords do not match"
                }
                else -> {
                    // Navigate to OTP
                    val intent = Intent(this, OtpActivity::class.java)
                    intent.putExtra("EMAIL", email)
                    startActivity(intent)
                    overridePendingTransition(0, 0)
                }
            }
        }

        binding.tvLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            overridePendingTransition(0, 0)
        }
    }
}