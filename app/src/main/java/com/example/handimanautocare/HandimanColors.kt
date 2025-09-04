package com.example.handimanautocare


import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

object HandimanColors {
    // Brand palette
    val TrioSunset = Color(0xFFE0222E)   // Accent / CTAs
    val TrioSunrise = Color(0xFFF1D043)  // Highlights
    val BondiBlueDark = Color(0xFF1A3A59)
    val BondiBlueLight = Color(0xFF5286AA)

    // Neutral helpers
    val OnDark = Color(0xFFE7EEF6)       // Text on dark
    val OnLight = Color(0xFF0E1621)      // Text on light
    val SurfaceDark = Color(0xFF142B42)  // Raised surfaces on dark
    val SurfaceLight = Color(0xFFF7FBFF) // Raised surfaces on light


    // ============== DARK THEME ==============
    private val DarkColors: ColorScheme = darkColorScheme(
        primary = TrioSunset,             // buttons, active icons
        onPrimary = Color.White,
        secondary = BondiBlueLight,       // chips, secondary buttons
        onSecondary = OnDark,
        tertiary = TrioSunrise,           // highlights (stars, badges)
        onTertiary = OnLight,

        background = BondiBlueDark,       // app background
        onBackground = OnDark,

        surface = SurfaceDark,            // cards, sheets
        onSurface = OnDark,

        error = TrioSunset,
        onError = Color.White,
    )

    // ============== LIGHT THEME ==============
    private val LightColors: ColorScheme = lightColorScheme(
        primary = TrioSunset,
        onPrimary = Color.White,
        secondary = BondiBlueLight,
        onSecondary = Color.White,        // better contrast on light
        tertiary = TrioSunrise,
        onTertiary = OnLight,

        background = Color(0xFFF2F6FA),   // very light bluish background
        onBackground = OnLight,

        surface = SurfaceLight,
        onSurface = OnLight,

        error = TrioSunset,
        onError = Color.White,
    )

}
