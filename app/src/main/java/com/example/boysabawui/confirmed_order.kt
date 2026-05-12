package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivityConfirmedOrderBinding
import java.text.SimpleDateFormat
import java.util.*

class ConfirmedOrderActivity : AppCompatActivity() {
    private lateinit var binding: ActivityConfirmedOrderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConfirmedOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val total   = intent.getDoubleExtra("TOTAL", 0.0)
        val method  = intent.getStringExtra("PAYMENT_METHOD") ?: "Cash"

        // Animations
        val bounceIn = AnimationUtils.loadAnimation(this, R.anim.bounce_in)
        val fadeInUp = AnimationUtils.loadAnimation(this, R.anim.fade_in_up)
        binding.tvCheckmark.startAnimation(bounceIn)
        binding.receiptCard.startAnimation(fadeInUp)
        binding.btnOrderAnother.startAnimation(fadeInUp)
        binding.btnBackHome.startAnimation(fadeInUp)

        // Set receipt data
        val orderId = "#ORD-${(100..999).random()}"
        binding.tvTransactionId.text = orderId
        binding.tvPaymentMethod.text = method
        binding.tvTotalPaid.text = "₱${"%.2f".format(total)}"

        val sdf = SimpleDateFormat("MMM d, yyyy - h:mm a", Locale.getDefault())
        binding.tvDateTime.text = sdf.format(Date())

        binding.btnOrderAnother.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }

        binding.btnBackHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
    }
}