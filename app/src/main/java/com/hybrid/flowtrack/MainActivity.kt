package com.hybrid.flowtrack

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.hybrid.flowtrack.ui.main.MainScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private var isLoading = true
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        splashScreen.setKeepOnScreenCondition {
            isLoading
        }
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(lightScrim = Color.GRAY, darkScrim = Color.GRAY)
        )
        setContent {
            MainScreen(
                changeSplashScreen = { isLoading = false }
            )
        }
    }
}
