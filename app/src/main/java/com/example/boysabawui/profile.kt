package com.example.boysabawui

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.view.Window
import android.view.animation.AnimationUtils
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivityProfileBinding
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding
    private var userName  = "Person"
    private var userEmail = "example@gmail.com"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        binding.tvName.startAnimation(fadeIn)

        updateProfileUI()

        binding.btnBack.setOnClickListener { finish() }

        // Edit avatar
        binding.btnEditAvatar.setOnClickListener {
            Toast.makeText(this, "Avatar editing coming soon!", Toast.LENGTH_SHORT).show()
        }

        // Personal info → edit dialog
        binding.cardPersonalInfo.setOnClickListener {
            showEditProfileDialog()
        }

        // Activity
        binding.cardActivity.setOnClickListener {
            Toast.makeText(this, "Recent purchases coming soon!", Toast.LENGTH_SHORT).show()
        }

        // Favorites
        binding.cardFavorites.setOnClickListener {
            Toast.makeText(this, "Favorites coming soon!", Toast.LENGTH_SHORT).show()
        }

        // Feedback
        binding.cardFeedback.setOnClickListener {
            showFeedbackDialog()
        }

        // Help
        binding.cardHelp.setOnClickListener {
            Toast.makeText(this, "Help Centre: Call +63 912 345 6789",
                Toast.LENGTH_LONG).show()
        }

        // Theme toggle
        binding.switchTheme.setOnCheckedChangeListener { _, isChecked ->
            Toast.makeText(this,
                if (isChecked) "Dark mode coming soon!" else "Light mode active",
                Toast.LENGTH_SHORT).show()
        }

        // Sign out
        binding.btnSignOut.setOnClickListener {
            showSignOutDialog()
        }

        // Bottom navigation
        binding.navHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            overridePendingTransition(0, 0)
        }
        binding.navMenu.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java))
            overridePendingTransition(0, 0)
        }
        binding.navCart.setOnClickListener {
            startActivity(Intent(this, CheckoutActivity::class.java))
            overridePendingTransition(0, 0)
        }
        binding.navProfile.setOnClickListener { }
    }

    private fun updateProfileUI() {
        binding.tvName.text  = userName
        binding.tvEmail.text = userEmail
    }

    // ── Edit profile dialog ──────────────────────────────────────
    private fun showEditProfileDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
            setBackgroundResource(R.drawable.dialog_background)
        }

        val title = TextView(this).apply {
            text = "✏️ Edit Profile"
            textSize = 18f
            setTypeface(null, android.graphics.Typeface.BOLD)
            setTextColor(android.graphics.Color.parseColor("#1A1A1A"))
        }
        layout.addView(title)

        val tilName = TextInputLayout(this,null,
            com.google.android.material.R.style
                .Widget_MaterialComponents_TextInputLayout_OutlinedBox).apply {
            hint = "Full Name"
            val p = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT)
            p.topMargin = 24
            layoutParams = p
        }
        val etName = TextInputEditText(this).apply {
            setText(userName)
            inputType = android.text.InputType.TYPE_CLASS_TEXT
        }
        tilName.addView(etName)
        layout.addView(tilName)

        val tilEmail = TextInputLayout(this, null,
            com.google.android.material.R.style
                .Widget_MaterialComponents_TextInputLayout_OutlinedBox).apply {
            hint = "Email"
            val p = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT)
            p.topMargin = 16
            p.bottomMargin = 24
            layoutParams = p
        }
        val etEmail = TextInputEditText(this).apply {
            setText(userEmail)
            inputType = android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
        }
        tilEmail.addView(etEmail)
        layout.addView(tilEmail)

        val btnSave = MaterialButton(this).apply {
            text = "Save Changes"
            setTextColor(android.graphics.Color.WHITE)
            backgroundTintList = android.content.res.ColorStateList.valueOf(
                android.graphics.Color.parseColor("#1C3A2A"))
            setOnClickListener {
                val name  = etName.text.toString().trim()
                val email = etEmail.text.toString().trim()
                if (name.isNotEmpty() && email.isNotEmpty()) {
                    userName  = name
                    userEmail = email
                    updateProfileUI()
                    dialog.dismiss()
                    Toast.makeText(this@ProfileActivity,
                        "Profile updated!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this@ProfileActivity,
                        "Fill all fields", Toast.LENGTH_SHORT).show()
                }
            }
        }
        layout.addView(btnSave)

        dialog.setContentView(layout)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.90).toInt(),
            LinearLayout.LayoutParams.WRAP_CONTENT)
        dialog.show()
    }

    // ── Feedback dialog ──────────────────────────────────────────
    private fun showFeedbackDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
            setBackgroundResource(R.drawable.dialog_background)
        }

        val title = TextView(this).apply {
            text = "💬 Share Feedback"
            textSize = 18f
            setTypeface(null, android.graphics.Typeface.BOLD)
            setTextColor(android.graphics.Color.parseColor("#1A1A1A"))
        }
        layout.addView(title)

        val tilFeedback = TextInputLayout(this, null,
            com.google.android.material.R.style
                .Widget_MaterialComponents_TextInputLayout_OutlinedBox).apply {
            hint = "Write your feedback..."
            val p = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT)
            p.topMargin = 24
            p.bottomMargin = 24
            layoutParams = p
        }
        val etFeedback = TextInputEditText(this).apply {
            inputType = android.text.InputType.TYPE_CLASS_TEXT or
                    android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE
            minLines = 4
        }
        tilFeedback.addView(etFeedback)
        layout.addView(tilFeedback)

        val btnSubmit = MaterialButton(this).apply {
            text = "Submit"
            setTextColor(android.graphics.Color.WHITE)
            backgroundTintList = android.content.res.ColorStateList.valueOf(
                android.graphics.Color.parseColor("#1C3A2A"))
            setOnClickListener {
                if (etFeedback.text.toString().trim().isNotEmpty()) {
                    dialog.dismiss()
                    Toast.makeText(this@ProfileActivity,
                        "Thank you for your feedback! 🙏",
                        Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this@ProfileActivity,
                        "Please write your feedback", Toast.LENGTH_SHORT).show()
                }
            }
        }
        layout.addView(btnSubmit)

        dialog.setContentView(layout)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.90).toInt(),
            LinearLayout.LayoutParams.WRAP_CONTENT)
        dialog.show()
    }

    // ── Sign out confirmation dialog ─────────────────────────────
    private fun showSignOutDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
            setBackgroundResource(R.drawable.dialog_background)
            gravity = android.view.Gravity.CENTER
        }

        val title = TextView(this).apply {
            text = "Sign Out?"
            textSize = 20f
            setTypeface(null, android.graphics.Typeface.BOLD)
            setTextColor(android.graphics.Color.parseColor("#1A1A1A"))
            gravity = android.view.Gravity.CENTER
        }
        layout.addView(title)

        val msg = TextView(this).apply {
            text = "Are you sure you want to sign out?"
            textSize = 14f
            setTextColor(android.graphics.Color.parseColor("#888888"))
            gravity = android.view.Gravity.CENTER
            val p = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT)
            p.topMargin = 12
            p.bottomMargin = 24
            layoutParams = p
        }
        layout.addView(msg)

        val btnRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        val btnCancel = MaterialButton(this).apply {
            text = "Cancel"
            setTextColor(android.graphics.Color.parseColor("#1C3A2A"))
            backgroundTintList = android.content.res.ColorStateList.valueOf(
                android.graphics.Color.WHITE)
            strokeColor = android.content.res.ColorStateList.valueOf(
                android.graphics.Color.parseColor("#DDDDDD"))
            strokeWidth = 2
            val p = LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            p.marginEnd = 8
            layoutParams = p
            setOnClickListener { dialog.dismiss() }
        }
        btnRow.addView(btnCancel)

        val btnSignOut = MaterialButton(this).apply {
            text = "Sign Out"
            setTextColor(android.graphics.Color.WHITE)
            backgroundTintList = android.content.res.ColorStateList.valueOf(
                android.graphics.Color.parseColor("#1C3A2A"))
            layoutParams = LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            setOnClickListener {
                dialog.dismiss()
                val intent = Intent(this@ProfileActivity, SignupActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
            }
        }
        btnRow.addView(btnSignOut)
        layout.addView(btnRow)

        dialog.setContentView(layout)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.88).toInt(),
            LinearLayout.LayoutParams.WRAP_CONTENT)
        dialog.show()
    }
}