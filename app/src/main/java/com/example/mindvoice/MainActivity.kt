package com.example.mindvoice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.mindvoice.navigation.NavGraph
import com.example.mindvoice.presentation.home.VoiceToTextParser
import com.example.mindvoice.ui.theme.MindVoiceTheme

class MainActivity : ComponentActivity() {
    private val voiceToTextParser by lazy {
        VoiceToTextParser(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MindVoiceTheme {
                val navController = rememberNavController()
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    NavGraph(
                        navController = navController,
                        voiceToTextParser = voiceToTextParser
                    )
                }
            }
        }
    }
}