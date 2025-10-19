package com.example.juegodecolores.utils

import kotlin.random.Random

class ColorGame {

    var currentLevel: GameLevel = GameLevel.LEVEL_1
        private set

    private var currentChallenge: ColorChallenge? = null

    fun generateColorChallenge(): ColorChallenge {
        val availableColors = GameColor.entries.toTypedArray()
        val displayColor = availableColors.random()
        val textColor = when (currentLevel) {
            GameLevel.LEVEL_1 -> displayColor
            GameLevel.LEVEL_2 -> {
                val differentColors = availableColors.filter { it != displayColor }
                differentColors.random()
            }
        }

        val colorName = when (currentLevel) {
            GameLevel.LEVEL_1 -> ""
            GameLevel.LEVEL_2 -> availableColors.random().displayName
        }

        val challenge = ColorChallenge(displayColor, textColor, colorName)
        currentChallenge = challenge
        return challenge
    }

    fun checkAnswer(selectedColor: GameColor): Boolean {
        return currentChallenge?.let { challenge ->
            when (currentLevel) {
                GameLevel.LEVEL_1 -> selectedColor == challenge.displayColor
                GameLevel.LEVEL_2 -> selectedColor == challenge.textColor
            }
        } ?: false
    }

    fun increaseDifficulty() {
        currentLevel = when (currentLevel) {
            GameLevel.LEVEL_1 -> GameLevel.LEVEL_2
            GameLevel.LEVEL_2 -> GameLevel.LEVEL_1
        }
    }
}

data class ColorChallenge(
    val displayColor: GameColor,
    val textColor: GameColor,
    val colorName: String
)

enum class GameColor(
    val colorValue: Int, // Cambiado de android.graphics.Color a Int
    val displayName: String
) {
    RED(0xFFFF0000.toInt(), "ROJO"),
    GREEN(0xFF00FF00.toInt(), "VERDE"),
    BLUE(0xFF0000FF.toInt(), "AZUL"),
    YELLOW(0xFFFFFF00.toInt(), "AMARILLO"),
    PURPLE(0xFF800080.toInt(), "MORADO"),
    ORANGE(0xFFFFA500.toInt(), "NARANJA"),
    PINK(0xFFFFC0CB.toInt(), "ROSA"),
    CYAN(0xFF00FFFF.toInt(), "CIAN");

    // Función simplificada sin necesidad de @RequiresApi
    fun toArgb(): Int = colorValue
}

enum class GameLevel(val levelNumber: Int) {
    LEVEL_1(1),
    LEVEL_2(2)
}