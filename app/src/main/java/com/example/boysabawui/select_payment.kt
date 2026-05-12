package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivitySelectPaymentBinding

class SelectPaymentActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySelectPaymentBinding
    private var selectedMethod = ""
    private var total = 0.0
    private var itemCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySelectPaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        total     = intent.getDoubleExtra("TOTAL", 0.0)
        itemCount = intent.getIntExtra("ITEM_COUNT", 0)

        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        binding.headerRow.startAnimation(fadeIn)

        // Set summary values
        binding.tvSubtotal.text        = "₱${"%.2f".format(total)}"
        binding.tvDiscount.text        = "- ₱0.00"
        binding.tvPaymentReceived.text = "₱0.00"
        binding.tvTotal.text           = "₱${"%.2f".format(total)}"

        setupPaymentMethods()

        binding.btnBack.setOnClickListener { finish() }

        binding.btnConfirmPayment.setOnClickListener {
            if (selectedMethod.isEmpty()) {
                Toast.makeText(this, "Please select a payment method",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, ConfirmedOrderActivity::class.java)
            intent.putExtra("TOTAL", total)
            intent.putExtra("PAYMENT_METHOD", selectedMethod)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
    }

    private fun setupPaymentMethods() {
        val methodMap = mapOf(
            binding.cardCash   to Pair(binding.radioCash,   "Cash"),
            binding.cardCredit to Pair(binding.radioCredit, "Card"),
            binding.cardGcash  to Pair(binding.radioGcash,  "GCash"),
            binding.cardPaypal to Pair(binding.radioPaypal, "PayPal")
        )
        methodMap.forEach { (card, pair) ->
            val (radio, method) = pair
            val click = android.view.View.OnClickListener {
                methodMap.values.forEach { (r, _) -> r.isChecked = false }
                radio.isChecked = true
                selectedMethod  = method
                methodMap.keys.forEach { c ->
                    c.setCardBackgroundColor(android.graphics.Color.WHITE)
                }
                card.setCardBackgroundColor(
                    android.graphics.Color.parseColor("#F1FFF7"))
                // Update payment received
                binding.tvPaymentReceived.text = "₱${"%.2f".format(total)}"
            }
            card.setOnClickListener(click)
            radio.setOnClickListener(click)
        }
    }
}