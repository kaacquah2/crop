package com.cropguard.ai.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.cropguard.ai.presentation.navigation.CropGuardNavGraph
import com.cropguard.ai.presentation.theme.CropGuardTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CropGuardTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CropGuardNavGraph()
                }
            }
        }
    }
}
