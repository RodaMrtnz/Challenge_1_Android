package com.example.testapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.testapp.pages.LoginPage
import com.example.testapp.pages.RegisterPage
import com.example.testapp.pages.WelcomePage
import com.example.testapp.ui.theme.TestAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestAppTheme {
                AppContent()
            }
        }
    }
}

@Composable
private fun AppContent() {
    var currentScreen by remember { mutableStateOf("welcome") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        when (currentScreen) {
            "welcome" -> WelcomePage(
                onLoginClick = { currentScreen = "login" },
                onRegisterClick = { currentScreen = "register" }
            )
            "login" -> LoginPage(
                onSignInClick = { /* Do nothing for now */ },
                onCreateAccountClick = { currentScreen = "register" }
            )
            "register" -> RegisterPage(
                onSignUpClick = { /* Do nothing for now */ },
                onAlreadyHaveAccountClick = { currentScreen = "login" }
            )
        }
    }
}
