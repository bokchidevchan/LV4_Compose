package com.bokchi.lv4_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import com.bokchi.lv4_compose.screen.main.MainScreen
import com.bokchi.lv4_compose.ui.theme.AppThemeController
import com.bokchi.lv4_compose.ui.theme.LV4_ComposeTheme
import com.bokchi.lv4_compose.ui.theme.LocalAppThemeController
import com.slack.circuit.foundation.CircuitCompositionLocals
import com.slack.circuit.foundation.CircuitContent
import com.slack.circuit.overlay.ContentWithOverlays

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val circuit = provideAppCircuit()

        setContent {
            var isDarkMode by rememberSaveable { mutableStateOf(false) }

            val controller = remember(isDarkMode) {
                object : AppThemeController {
                    override val isDarkMode: Boolean get() = isDarkMode
                    override fun setDarkMode(dark: Boolean) { isDarkMode = dark }
                    override fun toggle() { isDarkMode = !isDarkMode }
                }
            }

            LV4_ComposeTheme(darkTheme = isDarkMode) {
                CompositionLocalProvider(LocalAppThemeController provides controller) {
                    CircuitCompositionLocals(circuit) {
                        ContentWithOverlays {
                            CircuitContent(screen = MainScreen)
                        }
                    }
                }
            }
        }
    }
}
