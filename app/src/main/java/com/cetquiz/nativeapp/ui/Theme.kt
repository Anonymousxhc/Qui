package com.cetquiz.nativeapp.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

/** Theme state shared by the whole app. Toggle from the Info tab. */
object QuizTheme {
    var isLight by mutableStateOf(true)

    // Chromatic refraction uses AGSL runtime shaders, which crash the render
    // thread on some vendor ROMs (e.g. ColorOS). Keep it opt-in.
    var refractionEnabled by mutableStateOf(false)

    data class Palette(
        val background: Color,
        val surface: Color,
        val surfaceContainer: Color,
        val onBackground: Color,
        val muted: Color,
        val primary: Color,
        val correct: Color,
        val wrong: Color,
        val line: Color
    )

    val colors: Palette
        get() = if (isLight) Light else Dark

    private val Light = Palette(
        background = Color(0xFFF4F1FF),
        surface = Color(0xFFFFFFFF),
        surfaceContainer = Color(0xFFF7F5FF),
        onBackground = Color(0xFF17202A),
        muted = Color(0xFF687386),
        primary = Color(0xFF6D28D9),
        correct = Color(0xFF15803D),
        wrong = Color(0xFFB91C1C),
        line = Color(0xFFE2E7EF)
    )

    private val Dark = Palette(
        background = Color(0xFF121020),
        surface = Color(0xFF211D33),
        surfaceContainer = Color(0xFF2A2540),
        onBackground = Color(0xFFF4F1FF),
        muted = Color(0xFFB9B2CC),
        primary = Color(0xFFC4B5FD),
        correct = Color(0xFF86EFAC),
        wrong = Color(0xFFFCA5A5),
        line = Color(0xFF3A3450)
    )
}
