package com.inkboard.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.inkboard.app.feature.navigation.InkBoardNavHost
import com.inkboard.app.feature.theme.InkBoardTheme
import com.inkboard.app.feature.theme.Paper

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val largeText = application.inkBoard.settingsRepository.largeText
        setContent {
            InkBoardTheme(largeText = largeText) {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding(),
                    color = Paper
                ) {
                    InkBoardNavHost()
                }
            }
        }
    }
}
