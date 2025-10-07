package com.bokchi.lv4_compose.screen.nested

import androidx.compose.runtime.Composable
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter

class NestedAPresenter(private val navigator: Navigator) : Presenter<NestedAScreen.State> {
    @Composable
    override fun present(): NestedAScreen.State {
        return NestedAScreen.State(
            onGoNext = { navigator.goTo(AnotherScreen) },
            onResetRoot = { navigator.resetRoot(ParentScreen(InitialChild.B), saveState = false, restoreState = false) }
        )
    }
}

