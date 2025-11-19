package com.yesboss.mathstest

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.yesboss.mathstest.databinding.ActivityMainBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlin.random.Random
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var correctAnswer = 0
    private var currentMode = "Addition"
    private var currentDifficulty = "Easy"
    private var totalScore = 0
    private lateinit var db: AppDatabase
    private var questionTimer: CountDownTimer? = null
    private val QUESTION_TIME = 15000L // 15 seconds

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.get(this)

        val prefs = getSharedPreferences("prefs", MODE_PRIVATE)
        currentMode = prefs.getString("mode", "Addition") ?: "Addition"
        currentDifficulty = prefs.getString("difficulty", "Easy") ?: "Easy"

        updateUI()
        generateQuestion()

        // Check answer
        binding.btnCheck.setOnClickListener {
            questionTimer?.cancel()
            val userInput = binding.etAnswer.text.toString()
            if (userInput.isBlank()) return@setOnClickListener
            val userAnswer = userInput.toIntOrNull() ?: -99999

            if (userAnswer == correctAnswer) {
                val score = scoreForDifficulty()
                totalScore += score
                binding.tvResult.text = "Correct! +$score"
            } else {
                binding.tvResult.text = "Wrong! Correct: $correctAnswer"
            }

            binding.tvScore.text = "Score: $totalScore"
            saveScoreIfNeeded()
        }

        // Next question
        binding.btnNext.setOnClickListener {
            questionTimer?.cancel()
            binding.etAnswer.text.clear()
            binding.tvResult.text = ""
            generateQuestion()
        }

        // Settings
        binding.btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        // Scores
        binding.btnScores.setOnClickListener {
            startActivity(Intent(this, ScoreboardActivity::class.java))
        }
    }

    private fun scoreForDifficulty(): Int {
        return when (currentDifficulty) {
            "Easy" -> 10
            "Medium" -> 20
            "Hard" -> 40
            else -> 10
        }
    }

    private fun generateQuestion() {
        val range = when (currentDifficulty) {
            "Easy" -> 1..20
            "Medium" -> 10..100
            "Hard" -> 50..500
            else -> 1..20
        }

        val num1 = Random.nextInt(range.first, range.last)
        val num2 = Random.nextInt(range.first, range.last)

        when (currentMode) {
            "Addition" -> {
                correctAnswer = num1 + num2
                binding.tvQuestion.text = "$num1 + $num2 = ?"
            }
            "Subtraction" -> {
                val x = maxOf(num1, num2)
                val y = minOf(num1, num2)
                correctAnswer = x - y
                binding.tvQuestion.text = "$x - $y = ?"
            }
            "Multiplication" -> {
                correctAnswer = num1 * num2
                binding.tvQuestion.text = "$num1 × $num2 = ?"
            }
            "Division" -> {
                val divisor = Random.nextInt(1, range.last.coerceAtMost(50))
                val quotient = Random.nextInt(range.first, range.last)
                val dividend = divisor * quotient
                correctAnswer = quotient
                binding.tvQuestion.text = "$dividend ÷ $divisor = ?"
            }
        }

        startTimer()
    }

    private fun startTimer() {
        questionTimer?.cancel()
        questionTimer = object : CountDownTimer(QUESTION_TIME, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = millisUntilFinished / 1000
                binding.tvTimer.text = "Time: ${seconds}s"
            }

            override fun onFinish() {
                showTimeoutDialog()
            }
        }.start()
    }

    private fun showTimeoutDialog() {
        val builder = MaterialAlertDialogBuilder(this)
        builder.setTitle("Time's Up!")
        builder.setMessage("You didn’t answer in time. Score -10")
        builder.setPositiveButton("Try Again") { dialog, _ ->
            dialog.dismiss()
            totalScore -= 10
            if (totalScore < 0) totalScore = 0
            binding.tvScore.text = "Score: $totalScore"
            binding.etAnswer.text.clear()
            binding.tvResult.text = ""
            generateQuestion()
        }
        builder.setCancelable(false)
        val dialog = builder.create()
        dialog.show()
        dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE)
            .setTextColor(resources.getColor(android.R.color.holo_red_light))
        dialog.findViewById<TextView>(android.R.id.message)?.setTextColor(resources.getColor(android.R.color.white))
        dialog.findViewById<TextView>(android.R.id.title)?.setTextColor(resources.getColor(android.R.color.white))
    }

    private fun saveScoreIfNeeded() {
        val scoreEntry = Score(
            value = totalScore,
            difficulty = currentDifficulty,
            mode = currentMode,
            date = Date().time
        )
        db.scoreDao().insert(scoreEntry)
    }

    private fun updateUI() {
        binding.tvMode.text = currentMode
        binding.tvDifficulty.text = currentDifficulty
        binding.tvScore.text = "Score: $totalScore"
    }

    override fun onResume() {
        super.onResume()
        val prefs = getSharedPreferences("prefs", MODE_PRIVATE)
        currentMode = prefs.getString("mode", "Addition") ?: "Addition"
        currentDifficulty = prefs.getString("difficulty", "Easy") ?: "Easy"
        updateUI()
    }

    private fun showExitDialog() {
        val builder = MaterialAlertDialogBuilder(this)
        builder.setTitle("Exit App")
        builder.setMessage("Are you sure you want to exit?")
        builder.setPositiveButton("Yes") { dialog, _ ->
            dialog.dismiss()
            finish()
        }
        builder.setNegativeButton("No") { dialog, _ ->
            dialog.dismiss()
        }
        val dialog = builder.create()
        dialog.show()
        dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE)
            .setTextColor(resources.getColor(android.R.color.holo_red_light))
        dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_NEGATIVE)
            .setTextColor(resources.getColor(android.R.color.white))
        dialog.findViewById<TextView>(android.R.id.message)?.setTextColor(resources.getColor(android.R.color.white))
        dialog.findViewById<TextView>(android.R.id.title)?.setTextColor(resources.getColor(android.R.color.white))
    }

    override fun onBackPressed() {
        showExitDialog()
    }
}
