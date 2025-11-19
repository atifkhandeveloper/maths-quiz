package com.yesboss.mathstest


import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.yesboss.mathstest.databinding.ActivityOnboardingBinding

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding
    private lateinit var adapter: OnboardingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Check if onboarding was already completed
        val prefs = getSharedPreferences("prefs", MODE_PRIVATE)
        val completed = prefs.getBoolean("onboarding_completed", false)
        if (completed) {
            startMainActivity()
            finish()
            return
        }

        // Setup onboarding screens
        val items = listOf(
            OnboardingItem("Welcome", "Learn Math Quickly with Flash Cards!", R.drawable.icon),
            OnboardingItem("Multiple Modes", "Practice Addition, Subtraction, Multiplication, Division.", R.drawable.icon),
            OnboardingItem("Track Progress", "Save your score and see achievements.", R.drawable.icon)
        )

        adapter = OnboardingAdapter(items)
        binding.viewPager.adapter = adapter
        binding.dotsIndicator.setViewPager2(binding.viewPager)

        binding.btnNext.setOnClickListener {
            if (binding.viewPager.currentItem + 1 < items.size) {
                binding.viewPager.currentItem += 1
            } else {
                completeOnboarding()
            }
        }

        binding.btnSkip.setOnClickListener {
            completeOnboarding()
        }
    }

    private fun completeOnboarding() {
        val prefs = getSharedPreferences("prefs", MODE_PRIVATE)
        prefs.edit().putBoolean("onboarding_completed", true).apply()
        startMainActivity()
        finish()
    }

    private fun startMainActivity() {
        startActivity(Intent(this, MainActivity::class.java))
    }
}
