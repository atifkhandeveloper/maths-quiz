package com.yesboss.mathstest


import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.yesboss.mathstest.databinding.ActivityPrivacyBinding

class PrivacyPolicyActivity : AppCompatActivity() {
    private lateinit var b: ActivityPrivacyBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityPrivacyBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnAccept.setOnClickListener {
            startActivity(Intent(this, OnboardingActivity::class.java))
            finish()
        }
    }
}
