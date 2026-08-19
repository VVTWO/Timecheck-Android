package com.example.timecheck.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.timecheck.core.theme.TimeCheckTheme
import com.example.timecheck.shared.views.MainScreen
import com.example.timecheck.shared.views.SplashScreen

/**
 * Punto de entrada de la app.
 * Espejo de App/pruebaApp.swift en iOS.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TimeCheckTheme {
                RootContent()
            }
        }
    }
}

/**
 * Decide entre splash y contenido principal.
 * Espejo de App/ContentView.swift, que arranca mostrando SplashView.
 */
@Composable
private fun RootContent() {
    var showSplash by remember { mutableStateOf(true) }
    if (showSplash) {
        SplashScreen(onFinished = { showSplash = false })
    } else {
        MainScreen()
    }
}
