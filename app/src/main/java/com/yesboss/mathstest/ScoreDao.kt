package com.yesboss.mathstest


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ScoreDao {
    @Insert
    fun insert(score: Score)

    @Query("SELECT * FROM scores ORDER BY value DESC")
    fun allScores(): List<Score>
}
