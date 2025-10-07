package com.bokchi.lv4_compose.screen.nested

import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen

class NestedPresenterFactory : Presenter.Factory {
    override fun create(
        screen: Screen,
        navigator: Navigator,
        context: CircuitContext
    ): Presenter<*>? = when (screen) {
        is ParentScreen -> ParentPresenter(screen, navigator)
        is NestedAScreen -> NestedAPresenter(navigator)
        is NestedBScreen -> NestedBPresenter(navigator)
        is AnotherScreen -> AnotherPresenter(navigator)
        is TakePhotoScreen -> TakePhotoPresenter(navigator)
        else -> null
    }
}
