package com.bokchi.lv4_compose.screen.counter

import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize

// Counter Screen 정의
@Parcelize
object CounterScreen : Screen



// Counter State 인터페이스
interface CounterState : CircuitUiState {
    val count: Int
    val isPositive: Boolean get() = count > 0
    val isNegative: Boolean get() = count < 0

    // 이벤트 핸들러를 State의 메서드로 정의
    fun increment()
    fun decrement()
    fun reset()
}

