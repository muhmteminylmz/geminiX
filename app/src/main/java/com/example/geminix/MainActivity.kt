package com.example.geminix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.os.postDelayed
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.geminix.Factory.TweetViewModelFactory
import com.example.geminix.UseCases.GeminiTwitterUseCase
import com.example.geminix.data.repository.GeminiRepository
import com.example.geminix.ui.theme.GeminixTheme
import com.google.ai.client.generativeai.GenerativeModel
import kotlin.getValue
import com.example.geminix.BuildConfig
import android.os.Handler
import android.os.Looper


class MainActivity : ComponentActivity() {

    private val repository by lazy {
        GeminiRepository(
            generativeModel = GenerativeModel(
                modelName = "gemini-2.5-flash",
                apiKey = BuildConfig.apiKey
            )
        )
    }
    private var keepSplash = true
    private val useCase by lazy { GeminiTwitterUseCase(repository) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GeminixTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    TweetScreen(useCase)
                }
            }
        }
    }
}