package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivityLoginaccountBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginaccountBinding

    private val DEMO_EMAIL    = "customer@gmail.com"
    private val DEMO_PASSWORD = "password123"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginaccountBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // All entrance animations removed for instant loading after click.

        binding.btnLogin.setOnClickListener {
            val email    = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            when {
                email.isEmpty() -> {
                    binding.tvError.text = "Please enter your email"
                    binding.tilEmail.error = "Required"
                }
                password.isEmpty() -> {
                    binding.tvError.text = "Please enter your password"
                    binding.tilPassword.error = "Required"
                }
                email != DEMO_EMAIL || password != DEMO_PASSWORD -> {
                    binding.tvError.text = "Invalid email or password"
                    binding.tilEmail.error = " "
                    binding.tilPassword.error = " "
                }
                else -> {
                    val intent = Intent(this, HomeActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    overridePendingTransition(0, 0)
                }
            }
        }

        binding.tvSignUp.setOnClickListener {
            startActivity(Intent(this, CreateAccountActivity::class.java))
            overridePendingTransition(0, 0)
        }
        
        binding.btnFacebook.setOnClickListener { Toast.makeText(this, "Facebook login coming soon", Toast.LENGTH_SHORT).show() }
        binding.btnGoogle.setOnClickListener { Toast.makeText(this, "Google login coming soon", Toast.LENGTH_SHORT).show() }
    }
}