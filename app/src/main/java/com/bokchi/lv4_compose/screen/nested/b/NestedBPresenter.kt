package com.bokchi.lv4_compose.screen.nested

import androidx.compose.runtime.Composable
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter

class NestedBPresenter(private val navigator: Navigator) : Presenter<NestedBScreen.State> {
    @Composable
    override fun present(): NestedBScreen.State {
        return NestedBScreen.State(
            onGoNext = { navigator.goTo(AnotherScreen) },
            onResetRoot = { navigator.resetRoot(ParentScreen(InitialChild.A), saveState = false, restoreState = false) }
        )
    }
}

