package com.bokchi.lv4_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bokchi.lv4_compose.screen.counter.CounterScreen
import com.bokchi.lv4_compose.screen.counter.CounterState
import com.bokchi.lv4_compose.screen.counter.CounterPresenter
import com.bokchi.lv4_compose.screen.counter.CounterUi
import com.bokchi.lv4_compose.ui.theme.LV4_ComposeTheme
import com.slack.circuit.foundation.Circuit
import com.slack.circuit.foundation.CircuitCompositionLocals
import com.slack.circuit.foundation.NavigableCircuitContent
import com.slack.circuit.foundation.rememberCircuitNavigator
import com.slack.circuit.backstack.rememberSaveableBackStack

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val circuit = Circuit.Builder()
            // Counter 추가 (인터페이스 기반 State 패턴)
            .addPresenterFactory(CounterPresenter.Factory())
            .addUi<CounterScreen, CounterState> { state, modifier -> CounterUi(state, modifier) }
            .build()

        setContent {
            LV4_ComposeTheme {
                val backStack = rememberSaveableBackStack(root = CounterScreen)
                val navigator = rememberCircuitNavigator(backStack)

                CircuitCompositionLocals(circuit) {
                    NavigableCircuitContent(navigator = navigator, backStack = backStack)
                }
            }
        }
    }
}
