package com.example.boysabawui

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.example.boysabawui.databinding.ActivityCongratulationsBinding

class CongratulationsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCongratulationsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCongratulationsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Animations
        val fadeIn   = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val bounceIn = AnimationUtils.loadAnimation(this, R.anim.bounce_in)
        val fadeInUp = AnimationUtils.loadAnimation(this, R.anim.fade_in_up)

        binding.imgLogo.startAnimation(fadeIn)
        binding.tvCheckmark.startAnimation(bounceIn)
        binding.tvCongrats.startAnimation(fadeInUp)
        binding.tvProceed.startAnimation(fadeInUp)
        binding.btnLogin.startAnimation(fadeInUp)

        binding.btnLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        }
    }
}