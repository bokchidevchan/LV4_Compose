package com.bokchi.lv4_compose.circuit.counter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.slack.circuit.runtime.CircuitUiState

// State & Event
data class CounterUiState(
    val count: Int,
    val eventSink: (CounterEvent) -> Unit
) : CircuitUiState

sealed interface CounterEvent {
    data object Increase : CounterEvent
    data object Decrease : CounterEvent
}

// Ui 정의
@Composable
fun CounterUi(state: CounterUiState, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Count: ${state.count}",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Button(onClick = { state.eventSink(CounterEvent.Decrease) }) { Text("-") }
            Spacer(modifier = Modifier.width(16.dp))
            Button(onClick = { state.eventSink(CounterEvent.Increase) }) { Text("+") }
        }
    }
}
