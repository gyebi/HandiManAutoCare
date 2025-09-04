package com.example.handimanautocare

import android.R.attr.alpha
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Brand colors
val BondiBlueDark = Color(0xFF1A3A59)
val SurfaceDark   = Color(0xFF142B42)
val SurfaceLight  = Color(0xFFF7FBFF)

val DarkColors = darkColorScheme(
    primary = Color(0xFFE0222E),
    tertiary = Color(0xFFF1D043),
    background = BondiBlueDark,   // ← dark screen bg
    surface = SurfaceDark


)

/*
            // borders on dark → light, low-alpha
            val outline = Color.White.copy(alpha = 0.24f)
    val outlineVariant = Color.White.copy(alpha = 0.12f),

*/
 val LightColors = lightColorScheme(
    primary = Color(0xFFE0222E),
    tertiary = Color(0xFFF1D043),
    background = Color(0xFFF2F6FA), // ← light screen bg (or Color.White)
    surface = SurfaceLight
)

/*
val lightBorders = (
            // borders on light → dark, low-alpha
             outline = Color.Black.copy(alpha = 0.16f),
     outlineVariant = Color.Black.copy(alpha = 0.08f)
)
*/
@Composable
fun HandiTheme(
    isDarkTheme: Boolean,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (isDarkTheme) DarkColors else LightColors,
        typography = Typography(),
        content = content
    )
}
