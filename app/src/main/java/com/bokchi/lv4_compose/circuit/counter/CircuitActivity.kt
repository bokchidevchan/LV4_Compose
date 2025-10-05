package com.bokchi.lv4_compose.circuit.counter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.bokchi.lv4_compose.ui.theme.LV4_ComposeTheme
import com.slack.circuit.foundation.Circuit
import com.slack.circuit.foundation.CircuitCompositionLocals
import com.slack.circuit.foundation.CircuitContent

class CircuitActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val circuit = Circuit.Builder()
            .addPresenter<CounterScreen, CounterUiState> { _, _, _ ->
                CounterPresenter()
            }
            .addUi<CounterScreen, CounterUiState> { state, modifier ->
                CounterUi(state, modifier)
            }
            .build()

        setContent {
            LV4_ComposeTheme {
                CircuitCompositionLocals(circuit = circuit) {
                    CircuitContent(screen = CounterScreen, modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}
