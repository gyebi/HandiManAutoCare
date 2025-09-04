package com.example.handimanautocare

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.handimanautocare.app.navigation.AppNavigation


// In your Activity's setContent { ... } or app root:
@Composable
fun HandimanAppRoot() {
    var isDark by rememberSaveable { mutableStateOf(true) } // or isSystemInDarkTheme()

    HandiTheme(isDarkTheme = isDark) {   // <- your MaterialTheme switcher
        AppNavigation(
            isDarkTheme = isDark,
            onToggleTheme = { isDark = !isDark }   // <- flips the state
        )
    }
}
