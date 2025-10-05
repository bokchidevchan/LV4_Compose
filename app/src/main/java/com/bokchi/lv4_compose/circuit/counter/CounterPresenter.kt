package com.bokchi.lv4_compose.circuit.counter

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.slack.circuit.runtime.presenter.Presenter

// ViewModel 같은 역할
class CounterPresenter : Presenter<CounterUiState> {
    @Composable
    override fun present(): CounterUiState {
        var count by remember { mutableStateOf(0) }
        val eventSink: (CounterEvent) -> Unit = { event ->
            when (event) {
                is CounterEvent.Increase -> count++
                is CounterEvent.Decrease -> count--
            }
        }
        return CounterUiState(count = count, eventSink = eventSink)
    }
}
