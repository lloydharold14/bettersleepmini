package com.tech.tkh.bettersleepmini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.tech.tkh.bettersleepmini.presentation.ui.SoundGridScreen
import com.tech.tkh.bettersleepmini.ui.theme.BetterSleepMiniTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BetterSleepMiniTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SoundGridScreen()
                }
            }
        }
    }
}