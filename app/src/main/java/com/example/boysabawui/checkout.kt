package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.animation.AnimationUtils
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.boysabawui.databinding.ActivityCheckoutBinding
import com.google.android.material.button.MaterialButton

class CheckoutActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCheckoutBinding

    data class CartEntry(
        val name: String,
        val unitPrice: Double,
        var qty: Int
    )

    private val cartEntries = mutableListOf<CartEntry>()
    private var discountApplied = false
    private val DISCOUNT_RATE = 0.20

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Build cart from intent
        val names  = intent.getStringArrayListExtra("CART_NAMES")  ?: arrayListOf()
        val prices = intent.getStringArrayListExtra("CART_PRICES") ?: arrayListOf()
        val qtys   = intent.getIntegerArrayListExtra("CART_QTYS")  ?: arrayListOf()

        names.forEachIndexed { i, name ->
            cartEntries.add(CartEntry(
                name      = name,
                unitPrice = prices.getOrElse(i) { "99" }.toDoubleOrNull() ?: 99.0,
                qty       = qtys.getOrElse(i) { 1 }
            ))
        }

        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        binding.headerRow.startAnimation(fadeIn)

        renderItems()

        // Discount switch
        binding.switchDiscount.setOnCheckedChangeListener { _, isChecked ->
            discountApplied = isChecked
            refreshSummary()
        }

        binding.btnBack.setOnClickListener { finish() }

        binding.btnConfirmOrder.setOnClickListener {
            if (cartEntries.isEmpty()) {
                android.widget.Toast.makeText(this,
                    "Your cart is empty!", android.widget.Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, SelectPaymentActivity::class.java)
            intent.putExtra("TOTAL", calcTotal())
            intent.putExtra("ITEM_COUNT", cartEntries.sumOf { it.qty })
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
    }

    private fun renderItems() {
        binding.layoutOrderItems.removeAllViews()
        cartEntries.forEach { entry ->
            val view = LayoutInflater.from(this)
                .inflate(R.layout.item_order_review, binding.layoutOrderItems, false)

            view.findViewById<TextView>(R.id.tvOrderItemName).text     = entry.name
            view.findViewById<TextView>(R.id.tvOrderItemCategory).text = "Main Course"
            view.findViewById<TextView>(R.id.tvOrderQty).text          = entry.qty.toString()
            updateItemPrice(view.findViewById(R.id.tvOrderItemPrice), entry)

            view.findViewById<CardView>(R.id.btnPlus).setOnClickListener {
                entry.qty++
                view.findViewById<TextView>(R.id.tvOrderQty).text = entry.qty.toString()
                updateItemPrice(view.findViewById(R.id.tvOrderItemPrice), entry)
                refreshSummary()
            }

            view.findViewById<CardView>(R.id.btnMinus).setOnClickListener {
                if (entry.qty > 1) {
                    entry.qty--
                    view.findViewById<TextView>(R.id.tvOrderQty).text = entry.qty.toString()
                    updateItemPrice(view.findViewById(R.id.tvOrderItemPrice), entry)
                    refreshSummary()
                }
            }

            view.findViewById<MaterialButton>(R.id.btnRemove).setOnClickListener {
                cartEntries.remove(entry)
                renderItems()
                refreshSummary()
            }

            val anim = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            view.startAnimation(anim)
            binding.layoutOrderItems.addView(view)
        }
        refreshSummary()
    }

    private fun updateItemPrice(tv: TextView, entry: CartEntry) {
        tv.text = "₱ ${"%.2f".format(entry.unitPrice * entry.qty)}"
    }

    private fun calcSubtotal() = cartEntries.sumOf { it.unitPrice * it.qty }

    private fun calcTotal(): Double {
        val sub = calcSubtotal()
        val disc = if (discountApplied) sub * DISCOUNT_RATE else 0.0
        return sub - disc
    }

    private fun refreshSummary() {
        val sub  = calcSubtotal()
        val disc = if (discountApplied) sub * DISCOUNT_RATE else 0.0
        val total = sub - disc
        binding.tvSubtotal.text        = "₱${"%.2f".format(sub)}"
        binding.tvDiscount.text        = "- ₱${"%.2f".format(disc)}"
        binding.tvPaymentReceived.text = "₱0.00"
        binding.tvTotal.text           = "₱${"%.2f".format(total)}"
    }
}