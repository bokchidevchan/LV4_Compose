package com.bokchi.lv4_compose.screen.nested

import androidx.compose.runtime.Composable
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter

class AnotherPresenter(private val navigator: Navigator) : Presenter<AnotherScreen.State> {
    @Composable
    override fun present(): AnotherScreen.State {
        return AnotherScreen.State(
            onBack = { navigator.pop() }
        )
    }
}

