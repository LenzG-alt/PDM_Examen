package com.example.juegodecolores

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ScoreAdapter : RecyclerView.Adapter<ScoreAdapter.ScoreViewHolder>() {

    private val scores = mutableListOf<Int>()

    inner class ScoreViewHolder(view: View): RecyclerView.ViewHolder(view) {
        var sessionNumberTextView = view.findViewById<TextView>(R.id.sessionNumberTextView)
        var scoreTextView = view.findViewById<TextView>(R.id.scoreTextView)

        fun bind(score: Int, position: Int) {
            sessionNumberTextView.text = "Partida ${position + 1}"
            scoreTextView.text = "$score puntos"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScoreViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_score,parent,false)

        return ScoreViewHolder(view)
    }

    override fun onBindViewHolder(holder: ScoreViewHolder, position: Int) {
        val score = scores[position]
        holder.bind(score, position)
    }

    override fun getItemCount(): Int = scores.size

    fun updateScores(newScores: List<Int>) {
        scores.clear()
        scores.addAll(newScores)
        notifyDataSetChanged()
    }
}