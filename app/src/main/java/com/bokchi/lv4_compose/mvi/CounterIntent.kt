package com.bokchi.lv4_compose.mvi

sealed class CounterIntent {
    object Increase : CounterIntent()
    object Decrease : CounterIntent()
}
