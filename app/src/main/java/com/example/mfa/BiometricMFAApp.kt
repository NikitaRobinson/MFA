package com.example.mfa

import androidx.compose.runtime.*

@Composable
fun BiometricMFAApp() {
    var isPasswordValid by remember { mutableStateOf(false) }
    var isAuthenticated by remember { mutableStateOf(false) }

    when {
        !isPasswordValid -> MockLoginScreen(
            onLoginSuccess = { isPasswordValid = true }
        )

        !isAuthenticated -> BiometricPromptScreen(
            onAuthenticated = { isAuthenticated = true }
        )

        else -> AuthenticatedContent()
    }
}