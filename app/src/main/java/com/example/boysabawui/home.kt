package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivityHomeBinding
import com.google.android.material.button.MaterialButton

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding

    data class FoodItem(
        val name: String,
        val desc: String,
        val price: Double,
        val imageRes: Int,
        val category: String
    )

    private val allFoods = listOf(
        FoodItem("Chicken Adobo", "A Filipino classic! Tender chicken braised in soy sauce, vinegar, and garlic.", 99.0, R.drawable.chicken_adobo, "Mains"),
        FoodItem("Fried Bangus", "Crispy, golden-fried milkfish marinated in a savory blend of vinegar and garlic.", 99.0, R.drawable.fried_bangus, "Mains"),
        FoodItem("Ginataang", "A creamy and comforting vegetable stew simmered in rich coconut milk and spices.", 99.0, R.drawable.ginataan, "Mains"),
        FoodItem("Pinaputok na Butsi", "Savory and crispy fried pork intestines, perfectly seasoned for a delightful crunch.", 123.0, R.drawable.pinaputok_na_butsi, "Mains"),
        FoodItem("Pansit Overload", "Stir-fried noodles packed with savory meats, fresh vegetables, and toppings.", 99.0, R.drawable.pansit_overload, "Mains"),
        FoodItem("Dinuguan", "A rich and savory Filipino pork blood stew, slow-cooked with tender meat.", 99.0, R.drawable.dinuguan, "Mains"),
        FoodItem("Fried Chicken", "Golden crispy on the outside, juicy on the inside – perfectly seasoned chicken.", 99.0, R.drawable.fried_chicken, "Mains"),
        FoodItem("Shrimp Saute", "Plump juicy shrimp sautéed in a rich garlic butter sauce with a hint of lemon.", 99.0, R.drawable.shirmp_saute, "Mains"),
        FoodItem("Adobong Pusit", "Tender squid braised in its own ink, vinegar, and aromatic garlic.", 99.0, R.drawable.adobong_pusit, "Mains"),
        FoodItem("Sisig", "Sizzling chopped pork seasoned with calamansi, onions, and chili peppers.", 99.0, R.drawable.pork_sisig, "Mains")
    )

    private var currentCategory = "All"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val fadeInUp = AnimationUtils.loadAnimation(this, R.anim.fade_in_up)
        binding.cardBestSeller.startAnimation(fadeIn)

        renderFoods(allFoods)
        setupCategories()
        setupSearch()

        // Best seller Buy Now
        binding.btnBuyNow.setOnClickListener {
            openFoodDetail(allFoods[0])
        }

        // Favorite
        binding.btnFavorite.setOnClickListener {
            val current = binding.btnFavorite.text.toString()
            binding.btnFavorite.text = if (current == "🤍") "❤️" else "🤍"
        }

        // Bottom navigation
        binding.navHome.setOnClickListener { }
        binding.navMenu.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
            overridePendingTransition(0, 0)
        }
        binding.navCart.setOnClickListener {
            // Since Home doesn't have a local cart state like Menu, 
            // we just go to CheckoutActivity (which might be empty).
            // In a real app, this would be managed by a ViewModel.
            startActivity(Intent(this, CheckoutActivity::class.java))
            overridePendingTransition(0, 0)
        }
        binding.navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            overridePendingTransition(0, 0)
        }
    }

    private fun setupCategories() {
        val catMap = mapOf(
            binding.catAll      to "All",
            binding.catDrinks   to "Drinks",
            binding.catMains    to "Mains",
            binding.catAppetizer to "Appetizer",
            binding.catSoups    to "Soups"
        )

        catMap.forEach { (view, cat) ->
            view.setOnClickListener {
                currentCategory = cat
                catMap.keys.forEach { v ->
                    v.setBackgroundResource(R.drawable.tab_background)
                    v.getChildAt(1)?.let { tv ->
                        (tv as? TextView)?.apply {
                            setTextColor(android.graphics.Color.parseColor("#1A1A1A"))
                            setTypeface(null, android.graphics.Typeface.NORMAL)
                        }
                    }
                }
                view.setBackgroundResource(R.drawable.tab_selected_background)
                view.getChildAt(1)?.let { tv ->
                    (tv as? TextView)?.apply {
                        setTextColor(android.graphics.Color.parseColor("#1C3A2A"))
                        setTypeface(null, android.graphics.Typeface.BOLD)
                    }
                }

                val filtered = if (cat == "All") allFoods
                else allFoods.filter { it.category == cat }
                renderFoods(filtered)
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
                renderFoods(filtered)
            }
            override fun afterTextChanged(s: android.text.Editable?) {}
        })
    }

    private fun renderFoods(foods: List<FoodItem>) {
        binding.layoutFoodList.removeAllViews()

        if (foods.isEmpty()) {
            val tv = TextView(this)
            tv.text = "No items found"
            tv.textSize = 15f
            tv.gravity = android.view.Gravity.CENTER
            tv.setTextColor(android.graphics.Color.parseColor("#888888"))
            tv.setPadding(0, 40, 0, 40)
            binding.layoutFoodList.addView(tv)
            return
        }

        foods.forEach { food ->
            val view = LayoutInflater.from(this)
                .inflate(R.layout.item_food_suggested,
                    binding.layoutFoodList, false)

            view.findViewById<ImageView>(R.id.imgFood)
                .setImageResource(food.imageRes)
            view.findViewById<TextView>(R.id.tvFoodName).text = food.name
            view.findViewById<TextView>(R.id.tvFoodDesc).text  = food.desc
            view.findViewById<TextView>(R.id.tvFoodPrice).text =
                "₱${"%.2f".format(food.price)}"

            view.findViewById<MaterialButton>(R.id.btnBuy).setOnClickListener {
                openFoodDetail(food)
            }

            view.setOnClickListener { openFoodDetail(food) }

            val anim = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            view.startAnimation(anim)
            binding.layoutFoodList.addView(view)
        }
    }

    private fun openFoodDetail(food: FoodItem) {
        val intent = Intent(this, FoodDetailActivity::class.java)
        intent.putExtra("FOOD_NAME",  food.name)
        intent.putExtra("FOOD_DESC",  food.desc)
        intent.putExtra("FOOD_PRICE", "₱${"%.2f".format(food.price)}")
        intent.putExtra("FOOD_IMAGE", food.imageRes)
        startActivity(intent)
        overridePendingTransition(0, 0)
    }
}