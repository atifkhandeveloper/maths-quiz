package com.yesboss.mathstest


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.yesboss.mathstest.databinding.ActivityScoreboardBinding

class ScoreboardActivity : AppCompatActivity() {
    private lateinit var b: ActivityScoreboardBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityScoreboardBinding.inflate(layoutInflater)
        setContentView(b.root)

        val db = AppDatabase.get(this)
        val list = db.scoreDao().allScores()

        b.rvScores.layoutManager = LinearLayoutManager(this)
        b.rvScores.adapter = ScoreAdapter(list)
    }
}
