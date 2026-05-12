package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivityLoadingscreenBinding

class LoadingScreenActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoadingscreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoadingscreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Logo Pop Up Animation
        val logoIntro = AnimationUtils.loadAnimation(this, R.anim.logo_intro)
        binding.imgLogoSplash.startAnimation(logoIntro)

        // Delay for 2 seconds then proceed to SignupActivity
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, SignupActivity::class.java)
            startActivity(intent)
            // Use fade transition to make it smooth
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }, 2000)
    }
}