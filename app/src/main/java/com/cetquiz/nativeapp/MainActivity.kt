package com.cetquiz.nativeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import com.cetquiz.nativeapp.data.QuizRepository
import com.cetquiz.nativeapp.model.QuizTest
import com.cetquiz.nativeapp.ui.QuizApp
import com.cetquiz.nativeapp.ui.QuizTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            MaterialTheme(
                colorScheme = if (QuizTheme.isLight) lightColorScheme() else darkColorScheme()
            ) {
                var tests by remember { mutableStateOf<List<QuizTest>?>(null) }
                LaunchedEffect(Unit) {
                    tests = QuizRepository.load(this@MainActivity)
                }
                val data = tests
                if (data == null) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                } else {
                    QuizApp(data)
                }
            }
        }
    }
}
