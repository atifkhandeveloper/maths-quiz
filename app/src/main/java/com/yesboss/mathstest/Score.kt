package com.yesboss.mathstest


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scores")
data class Score(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val value: Int,
    val difficulty: String,
    val mode: String,
    val date: Long
)
