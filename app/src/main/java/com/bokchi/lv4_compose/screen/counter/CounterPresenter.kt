package com.bokchi.lv4_compose.screen.counter

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen

class CounterPresenter : Presenter<CounterState> {

    @Composable
    override fun present(): CounterState {
        return remember {
            object : CounterState {
                override var count by mutableIntStateOf(0)
                    private set // 외부에서는 읽기만 가능

                override fun increment() {
                    count++
                }

                override fun decrement() {
                    count--
                }

                override fun reset() {
                    count = 0
                }
            }
        }
    }

    class Factory : Presenter.Factory {
        override fun create(
            screen: Screen,
            navigator: Navigator,
            context: CircuitContext
        ): Presenter<*>? {
            return when (screen) {
                is CounterScreen -> CounterPresenter()
                else -> null
            }
        }
    }
}

