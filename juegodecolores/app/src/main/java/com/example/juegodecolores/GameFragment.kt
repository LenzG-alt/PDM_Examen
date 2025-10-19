package com.example.juegodecolores

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.os.CountDownTimer
import android.view.View
import androidx.core.graphics.toColorInt
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.juegodecolores.utils.ColorGame
import com.example.juegodecolores.utils.GameColor
import com.example.juegodecolores.utils.GameLevel

class GameFragment : Fragment(R.layout.fragment_game) {

    lateinit var levelTextView: TextView

    lateinit var scoreTextView: TextView

    lateinit var timerTextView: TextView
    lateinit var colorDisplay: View
    lateinit var colorText: TextView

    private lateinit var game: ColorGame
    private lateinit var timer: CountDownTimer
    private var currentScore = 0
    private var timeLeft = 30000L


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val redButton = view.findViewById<Button>(R.id.redButton)
        val greenButton = view.findViewById<Button>(R.id.greenButton)
        val blueButton = view.findViewById<Button>(R.id.blueButton)
        val yellowButton = view.findViewById<Button>(R.id.yellowButton)
        val purpleButton = view.findViewById<Button>(R.id.purpleButton)
        val orangeButton = view.findViewById<Button>(R.id.orangeButton)
        val pinkButton = view.findViewById<Button>(R.id.pinkButton)
        val cyanButton = view.findViewById<Button>(R.id.cyanButton)

        colorDisplay = view.findViewById<TextView>(R.id.colorDisplay)
        colorText = view.findViewById<TextView>(R.id.colorText)
        scoreTextView = view.findViewById<TextView>(R.id.scoreTextView)
        timerTextView = view.findViewById<TextView>(R.id.timerTextView)
        levelTextView = view.findViewById<TextView>(R.id.levelTextView)

        initGame()

        redButton.setOnClickListener { checkAnswer(GameColor.RED) }
        greenButton.setOnClickListener { checkAnswer(GameColor.GREEN) }
        blueButton.setOnClickListener { checkAnswer(GameColor.BLUE) }
        yellowButton.setOnClickListener { checkAnswer(GameColor.YELLOW) }
        purpleButton.setOnClickListener { checkAnswer(GameColor.PURPLE) }
        orangeButton.setOnClickListener { checkAnswer(GameColor.ORANGE) }
        pinkButton.setOnClickListener { checkAnswer(GameColor.PINK) }
        cyanButton.setOnClickListener { checkAnswer(GameColor.CYAN) }


        startTimer()
        updateDisplay()
    }

    private fun initGame() {
        game = ColorGame()
        currentScore = 0
        timeLeft = 30000L
        generateNewColor()
    }


    private fun checkAnswer(selectedColor: GameColor) {
        if (game.checkAnswer(selectedColor)) {
            currentScore++
            if (currentScore % 10 == 0) {
                game.increaseDifficulty()
                updateLevel()
            }
            generateNewColor()
            updateScore()
        }
    }

    private fun generateNewColor() {
        val colorChallenge = game.generateColorChallenge()

        // Usar el valor ARGB directamente del enum
        colorDisplay.setBackgroundColor(colorChallenge.displayColor.toArgb())

        when (game.currentLevel) {
            GameLevel.LEVEL_1 -> {
                colorText.text = ""
                colorText.setBackgroundColor(colorChallenge.displayColor.toArgb())
            }
            GameLevel.LEVEL_2 -> {
                colorText.text = colorChallenge.colorName
                colorText.setTextColor(colorChallenge.textColor.toArgb())
                colorText.setBackgroundColor("#00FF0000".toColorInt())
            }
        }
    }

    private fun startTimer() {
        timer = object : CountDownTimer(timeLeft, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeft = millisUntilFinished
                updateTimer()
            }

            override fun onFinish() {
                endGame()
            }
        }.start()
    }

    private fun updateDisplay() {
        updateScore()
        updateTimer()
        updateLevel()
    }

    private fun updateScore() {
        scoreTextView.text = getString(R.string.score, currentScore)
    }

    private fun updateTimer() {
        timerTextView.text = getString(R.string.time, timeLeft / 1000)
    }

    private fun updateLevel() {
        levelTextView.text = getString(R.string.level, game.currentLevel.levelNumber)
    }

    private fun endGame() {
        timer.cancel()

        // Navegar al ResultFragment con Bundle
        val bundle = Bundle().apply {
            putInt("score", currentScore)
        }
        findNavController().navigate(R.id.action_gameFragment_to_resultFragment, bundle)
    }

    override fun onPause() {
        super.onPause()
        timer.cancel()
    }

    override fun onResume() {
        super.onResume()
        if (::timer.isInitialized && timeLeft > 0) {
            startTimer()
        }
    }
}