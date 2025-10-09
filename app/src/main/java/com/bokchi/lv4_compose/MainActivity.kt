package com.bokchi.lv4_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bokchi.lv4_compose.screen.main.MainScreen
import com.bokchi.lv4_compose.ui.theme.LV4_ComposeTheme
import com.slack.circuit.foundation.CircuitCompositionLocals
import com.slack.circuit.foundation.CircuitContent
import com.slack.circuit.overlay.ContentWithOverlays

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val circuit = provideAppCircuit()

        setContent {
            LV4_ComposeTheme {
                CircuitCompositionLocals(circuit) {
                    ContentWithOverlays {
                        CircuitContent(screen = MainScreen)
                    }
                }
            }
        }
    }
}
