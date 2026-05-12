package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivityFoodDetailBinding

class FoodDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFoodDetailBinding
    private var quantity = 1
    private var isFav = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFoodDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name  = intent.getStringExtra("FOOD_NAME")  ?: ""
        val desc  = intent.getStringExtra("FOOD_DESC")  ?: ""
        val price = intent.getStringExtra("FOOD_PRICE") ?: "₱99.00"
        val img   = intent.getIntExtra("FOOD_IMAGE", R.drawable.food_chicken_adobo)

        binding.imgFood.setImageResource(img)
        binding.tvFoodName.text  = name.uppercase()
        binding.tvDescription.text = desc
        binding.tvPrice.text     = price
        binding.tvQuantity.text  = quantity.toString()

        // Animations
        val fadeIn   = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val bounceIn = AnimationUtils.loadAnimation(this, R.anim.bounce_in)
        binding.imgFood.startAnimation(fadeIn)
        binding.btnBuyNow.startAnimation(bounceIn)

        binding.btnBack.setOnClickListener { finish() }

        // Favorite toggle
        binding.btnFavorite.setOnClickListener {
            isFav = !isFav
            binding.btnFavorite.text = if (isFav) "❤️" else "🤍"
            val msg = if (isFav) "Added to favorites!" else "Removed from favorites"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        // Quantity
        binding.btnPlus.setOnClickListener {
            quantity++
            binding.tvQuantity.text = quantity.toString()
        }

        binding.btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                binding.tvQuantity.text = quantity.toString()
            }
        }

        // Add to cart
        binding.btnAddToCart.setOnClickListener {
            Toast.makeText(this,
                "$name x$quantity added to cart!",
                Toast.LENGTH_SHORT).show()
        }

        // Buy now → Checkout
        binding.btnBuyNow.setOnClickListener {
            val priceValue = price.replace("₱", "").toDoubleOrNull() ?: 99.0
            val intent = Intent(this, CheckoutActivity::class.java)
            intent.putStringArrayListExtra("CART_NAMES", arrayListOf(name))
            intent.putStringArrayListExtra("CART_PRICES",
                arrayListOf(priceValue.toString()))
            intent.putIntegerArrayListExtra("CART_QTYS", arrayListOf(quantity))
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
    }
}