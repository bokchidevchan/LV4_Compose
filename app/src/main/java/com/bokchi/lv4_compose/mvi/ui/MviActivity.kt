package com.bokchi.lv4_compose.mvi.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bokchi.lv4_compose.ui.theme.LV4_ComposeTheme

class MviActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LV4_ComposeTheme {
                CounterScreen()
            }
        }
    }
}

