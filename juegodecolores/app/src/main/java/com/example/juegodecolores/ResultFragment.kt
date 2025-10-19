package com.example.juegodecolores

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.juegodecolores.utils.PreferencesManager


class ResultFragment : Fragment(R.layout.fragment_result) {

    lateinit var currentScoreTextView: TextView
    lateinit var highScoreTextView: TextView
    lateinit var playAgainButton: Button
    lateinit var returnButton: Button
    private lateinit var scoreAdapter: ScoreAdapter
    private lateinit var scoresRecyclerView: RecyclerView
    private lateinit var preferencesManager: PreferencesManager
    private var sessionScores = mutableListOf<Int>()


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        currentScoreTextView = view.findViewById<TextView>(R.id.currentScoreTextView)
        highScoreTextView = view.findViewById<TextView>(R.id.highScoreTextView)

        playAgainButton = view.findViewById<Button>(R.id.playAgainButton)
        returnButton = view.findViewById<Button>(R.id.returnButton)
        preferencesManager = PreferencesManager(requireContext())
        initRecyclerView()
        processScore()
        setupClickListeners()
    }

    private fun processScore() {
        // Obtener el score del Bundle
        val score = arguments?.getInt("score", 0) ?: 0

        // Agregar al historial
        sessionScores.add(score)
        scoreAdapter.updateScores(sessionScores)

        // Actualizar puntuación máxima
        val highScore = preferencesManager.getHighScore()
        if (score > highScore) {
            preferencesManager.saveHighScore(score)
        }

        val currentHighScore = preferencesManager.getHighScore()

        currentScoreTextView.text = getString(R.string.current_score, score)
        highScoreTextView.text = getString(R.string.high_score, currentHighScore)
    }

    private fun initRecyclerView() {
        scoreAdapter = ScoreAdapter()
        scoresRecyclerView = requireView().findViewById<RecyclerView>(R.id.scoresRecyclerView)
        scoresRecyclerView.adapter = scoreAdapter
        scoresRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        scoresRecyclerView.addItemDecoration(DividerItemDecoration(requireContext(), DividerItemDecoration.VERTICAL))
    }

    private fun setupClickListeners() {
        playAgainButton.setOnClickListener {
            findNavController().navigate(R.id.action_resultFragment_to_gameFragment)
        }

        returnButton.setOnClickListener {
            findNavController().navigate(R.id.action_resultFragment_to_welcomeFragment)
        }
    }

}