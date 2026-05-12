package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivityMenuBinding
import com.google.android.material.button.MaterialButton

class MenuActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMenuBinding

    data class FoodItem(
        val name: String,
        val desc: String,
        val price: Double,
        val imageRes: Int,
        val category: String
    )

    data class CartItem(val item: FoodItem, var qty: Int = 1)

    private val cart = mutableListOf<CartItem>()
    private var currentCategory = "All"

    private val allFoods = listOf(
        FoodItem("Pinaputok na Butsi", "Savory and crispy fried pork intestines, perfectly seasoned for a delightful crunch.", 99.0, R.drawable.pinaputok_na_butsi, "Mains"),
        FoodItem("Shrimp Saute", "Plump juicy shrimp sautéed in a rich garlic butter sauce with a hint of lemon.", 99.0, R.drawable.shirmp_saute, "Mains"),
        FoodItem("Chicken Adobo", "A Filipino classic! Tender chicken braised in soy sauce, vinegar, and garlic.", 99.0, R.drawable.chicken_adobo, "Mains"),
        FoodItem("Pansit Overload", "Stir-fried noodles packed with savory meats, fresh vegetables, and toppings.", 99.0, R.drawable.pansit_overload, "Mains"),
        FoodItem("Dinuguan", "A rich and savory Filipino pork blood stew, slow-cooked with tender meat.", 99.0, R.drawable.dinuguan, "Mains"),
        FoodItem("Fried Chicken", "Golden crispy on the outside, juicy on the inside – perfectly seasoned chicken.", 99.0, R.drawable.fried_chicken, "Mains"),
        FoodItem("Fried Bangus", "Crispy, golden-fried milkfish marinated in a savory blend of vinegar and garlic.", 99.0, R.drawable.fried_bangus, "Mains"),
        FoodItem("Ginataang", "A creamy and comforting vegetable stew simmered in rich coconut milk and spices.", 99.0, R.drawable.ginataan, "Mains"),
        FoodItem("Adobong Pusit", "Tender squid braised in its own ink, vinegar, and aromatic garlic.", 99.0, R.drawable.adobong_pusit, "Mains"),
        FoodItem("Sisig", "Sizzling chopped pork seasoned with calamansi, onions, and chili peppers.", 99.0, R.drawable.pork_sisig, "Mains")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        binding.tvMenuLabel.startAnimation(fadeIn)

        renderGrid(allFoods)
        setupCategories()
        setupSearch()

        binding.btnBack.setOnClickListener { finish() }

        binding.btnCheckout.setOnClickListener {
            if (cart.isEmpty()) {
                Toast.makeText(this, "Add items first!", Toast.LENGTH_SHORT).show()
            } else {
                goToCheckout()
            }
        }

        // Bottom navigation
        binding.navHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }
        binding.navMenu.setOnClickListener { }
        binding.navCart.setOnClickListener {
            if (cart.isEmpty()) {
                Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show()
            } else {
                goToCheckout()
            }
        }
        binding.navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            overridePendingTransition(0, 0)
        }
    }

    private fun setupCategories() {
        val catMap = mapOf(
            binding.catAll to "All",
            binding.catDrinks to "Drinks",
            binding.catMains to "Mains",
            binding.catAppetizer to "Appetizer",
            binding.catSoups to "Soups"
        )
        catMap.forEach { (view, cat) ->
            view.setOnClickListener {
                currentCategory = cat
                catMap.keys.forEach { v ->
                    v.setBackgroundResource(R.drawable.tab_background)
                    (v.getChildAt(1) as? TextView)?.apply {
                        setTextColor(android.graphics.Color.parseColor("#1A1A1A"))
                        setTypeface(null, android.graphics.Typeface.NORMAL)
                    }
                }
                view.setBackgroundResource(R.drawable.tab_selected_background)
                (view.getChildAt(1) as? TextView)?.apply {
                    setTextColor(android.graphics.Color.parseColor("#1C3A2A"))
                    setTypeface(null, android.graphics.Typeface.BOLD)
                }
                val filtered = if (cat == "All") allFoods
                else allFoods.filter { it.category == cat }
                renderGrid(filtered)
            }
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim()
                val base = if (currentCategory == "All") allFoods
                else allFoods.filter { it.category == currentCategory }
                val filtered = if (query.isEmpty()) base
                else base.filter { it.name.contains(query, ignoreCase = true) }
                renderGrid(filtered)
            }
            override fun afterTextChanged(s: android.text.Editable?) {}
        })
    }

    private fun renderGrid(items: List<FoodItem>) {
        binding.layoutMenuGrid.removeAllViews()
        items.chunked(2).forEach { pair ->
            val row = android.widget.LinearLayout(this).apply {
                orientation = android.widget.LinearLayout.HORIZONTAL
                layoutParams = android.widget.LinearLayout.LayoutParams(
                    android.widget.LinearLayout.LayoutParams.MATCH_PARENT,
                    android.widget.LinearLayout.LayoutParams.WRAP_CONTENT
                )
            }
            pair.forEach { food ->
                val card = LayoutInflater.from(this)
                    .inflate(R.layout.item_menu_card, row, false)

                card.findViewById<ImageView>(R.id.imgFood).setImageResource(food.imageRes)
                card.findViewById<TextView>(R.id.tvFoodName).text = food.name
                card.findViewById<TextView>(R.id.tvFoodPrice).text =
                    "₱${"%.2f".format(food.price)}"

                val tvQty = card.findViewById<TextView>(R.id.tvCartQty)
                refreshBadge(food, tvQty)

                card.findViewById<android.view.View>(R.id.btnAddToCart).setOnClickListener {
                    addToCart(food)
                    refreshBadge(food, tvQty)
                    updateBottomBar()
                }

                card.findViewById<android.view.View>(R.id.btnRemoveFromCart).setOnClickListener {
                    removeFromCart(food)
                    refreshBadge(food, tvQty)
                    updateBottomBar()
                }

                card.setOnClickListener {
                    val intent = Intent(this, FoodDetailActivity::class.java)
                    intent.putExtra("FOOD_NAME", food.name)
                    intent.putExtra("FOOD_DESC", food.desc)
                    intent.putExtra("FOOD_PRICE", "₱${"%.2f".format(food.price)}")
                    intent.putExtra("FOOD_IMAGE", food.imageRes)
                    startActivity(intent)
                    overridePendingTransition(0, 0)
                }

                card.setOnLongClickListener {
                    removeFromCart(food)
                    refreshBadge(food, tvQty)
                    updateBottomBar()
                    true
                }

                row.addView(card)
            }
            if (pair.size == 1) {
                val spacer = android.view.View(this).apply {
                    layoutParams = android.widget.LinearLayout.LayoutParams(
                        0, android.widget.LinearLayout.LayoutParams.MATCH_PARENT, 1f)
                }
                row.addView(spacer)
            }
            val anim = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            row.startAnimation(anim)
            binding.layoutMenuGrid.addView(row)
        }
    }

    private fun addToCart(food: FoodItem) {
        val existing = cart.find { it.item.name == food.name }
        if (existing != null) existing.qty++
        else cart.add(CartItem(food))
    }

    private fun removeFromCart(food: FoodItem) {
        val existing = cart.find { it.item.name == food.name }
        if (existing != null) {
            if (existing.qty > 1) existing.qty--
            else cart.remove(existing)
        }
    }

    private fun refreshBadge(food: FoodItem, tvQty: TextView) {
        val cartItem = cart.find { it.item.name == food.name }
        if (cartItem != null && cartItem.qty > 0) {
            tvQty.visibility = android.view.View.VISIBLE
            tvQty.text = cartItem.qty.toString()
        } else {
            tvQty.visibility = android.view.View.GONE
        }
    }

    private fun updateBottomBar() {
        val total = cart.sumOf { it.item.price * it.qty }
        val qty   = cart.sumOf { it.qty }
        binding.tvTotalAmount.text = "₱${"%.2f".format(total)}"
        binding.btnCheckout.text   = "₱${"%.2f".format(total)}"
        binding.tvCartBadge.visibility =
            if (qty > 0) android.view.View.VISIBLE else android.view.View.GONE
        binding.tvCartBadge.text = qty.toString()
    }

    private fun goToCheckout() {
        val intent = Intent(this, CheckoutActivity::class.java)
        intent.putStringArrayListExtra("CART_NAMES",
            ArrayList(cart.map { it.item.name }))
        intent.putStringArrayListExtra("CART_PRICES",
            ArrayList(cart.map { it.item.price.toString() }))
        intent.putIntegerArrayListExtra("CART_QTYS",
            ArrayList(cart.map { it.qty }))
        startActivity(intent)
        overridePendingTransition(0, 0)
    }
}