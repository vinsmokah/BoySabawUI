package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivitySignupBinding

class SignupActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySignupBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Run intro when layout is ready
        binding.root.post {
            performGrabStyleIntro()
        }

        // Snappy navigation: Remove all transitions on clicks
        binding.btnSignIn.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            overridePendingTransition(0, 0)
        }

        binding.btnSignUp.setOnClickListener {
            startActivity(Intent(this, CreateAccountActivity::class.java))
            overridePendingTransition(0, 0)
        }
    }

    private fun performGrabStyleIntro() {
        val rootHeight = binding.root.height.toFloat()
        val logoHeight = binding.imgLogo.height.toFloat()
        val logoTop = binding.imgLogo.top.toFloat()
        
        // Calculate centering offset
        val logoFinalCenterY = logoTop + (logoHeight / 2f)
        val screenCenterY = rootHeight / 2f
        val centeringOffset = screenCenterY - logoFinalCenterY

        // Prepare Logo in center
        binding.imgLogo.translationY = centeringOffset
        binding.imgLogo.scaleX = 0f
        binding.imgLogo.scaleY = 0f
        binding.imgLogo.alpha = 0f
        binding.imgLogo.visibility = View.VISIBLE

        // 1. Logo Pops Up in the center
        binding.imgLogo.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(450)
            .setInterpolator(OvershootInterpolator())
            .withEndAction {
                // 2. Glide Up smoothly
                binding.imgLogo.animate()
                    .translationY(0f)
                    .setDuration(550)
                    .setInterpolator(DecelerateInterpolator())
                    .setStartDelay(150) // Brief pause after pop
                    .withEndAction {
                        // 3. Staggered Pop for other elements
                        revealElementsStaggered()
                    }
                    .start()
            }
            .start()
    }

    private fun revealElementsStaggered() {
        val elements = listOf(
            binding.tvWelcome, 
            binding.tvSubtitle, 
            binding.btnSignIn, 
            binding.btnSignUp
        )

        elements.forEachIndexed { index, view ->
            // Set initial state for animation to avoid flicker
            view.alpha = 0f
            view.scaleX = 0.8f
            view.scaleY = 0.8f
            view.visibility = View.VISIBLE

            view.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setStartDelay((index * 120).toLong())
                .setDuration(450)
                .setInterpolator(OvershootInterpolator(1.2f))
                .start()
        }
    }
}