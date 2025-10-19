package com.example.juegodecolores.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class PreferencesManager(context: Context) {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("game_preferences", Context.MODE_PRIVATE)

    private companion object {
        const val KEY_HIGH_SCORE = "high_score"
    }

    fun saveHighScore(score: Int) {
        sharedPreferences.edit { putInt(KEY_HIGH_SCORE, score) }
    }

    fun getHighScore(): Int {
        return sharedPreferences.getInt(KEY_HIGH_SCORE, 0)
    }
}