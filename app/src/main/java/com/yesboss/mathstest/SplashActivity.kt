package com.yesboss.mathstest

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.os.Handler
import androidx.appcompat.app.AppCompatActivity
import com.yesboss.mathstest.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {
    private lateinit var b: ActivitySplashBinding
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(b.root)

        prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE)
        val isFirstTime = prefs.getBoolean("isFirstTime", true)

        Handler(mainLooper).postDelayed({
            if (isFirstTime) {
                // First time: Show Privacy Policy
                startActivity(Intent(this, PrivacyPolicyActivity::class.java))
                prefs.edit().putBoolean("isFirstTime", false).apply()
            } else {
                // Not first time: Go to MainActivity
                startActivity(Intent(this, MainActivity::class.java))
            }
            finish()
        }, 1600)
    }
}
