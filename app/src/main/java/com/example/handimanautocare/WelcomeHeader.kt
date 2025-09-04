package com.example.handimanautocare

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import com.google.firebase.Firebase
import com.google.firebase.auth.auth


@Composable
fun WelcomeHeader(explicitName: String? = null) {
    val raw = explicitName ?: Firebase.auth.currentUser?.displayName
    val first = raw?.trim()?.takeIf { it.isNotEmpty() }?.substringBefore(' ') ?: "there"
    Text(
        text = "Welcome, $first",
        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onBackground
    )
}
