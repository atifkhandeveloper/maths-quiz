package com.yesboss.mathstest


import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.yesboss.mathstest.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var b: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(b.root)

        // Theme options (simplified - uses AppCompatDelegate if expanded)

        // populate spinners
        val modes = listOf("Addition", "Subtraction", "Multiplication", "Division")
        val diff = listOf("Easy", "Medium", "Hard")
        b.spinnerMode.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, modes)
        b.spinnerDifficulty.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, diff)

        // load saved
        val prefs = getSharedPreferences("prefs", MODE_PRIVATE)
        val mode = prefs.getString("mode", "Addition") ?: "Addition"
        val difficulty = prefs.getString("difficulty", "Easy") ?: "Easy"
        b.spinnerMode.setSelection(modes.indexOf(mode))
        b.spinnerDifficulty.setSelection(diff.indexOf(difficulty))

        b.btnRate.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=com.yesboss.mathstest")))
        }

        b.btnShare.setOnClickListener {
            val i = Intent(Intent.ACTION_SEND)
            i.type = "text/plain"
            i.putExtra(Intent.EXTRA_TEXT, "Try FlashCard Math Pro!")
            startActivity(i)
        }
    }

    override fun onPause() {
        super.onPause()
        // save settings
        val prefs = getSharedPreferences("prefs", MODE_PRIVATE)
        val edit = prefs.edit()
        edit.putString("mode", b.spinnerMode.selectedItem.toString())
        edit.putString("difficulty", b.spinnerDifficulty.selectedItem.toString())
        edit.apply()
    }
}
