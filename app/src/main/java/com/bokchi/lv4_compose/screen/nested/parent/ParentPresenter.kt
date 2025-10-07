package com.bokchi.lv4_compose.screen.nested

import androidx.compose.runtime.Composable
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter

class ParentPresenter(
    private val screen: ParentScreen,
    private val navigator: Navigator
) : Presenter<ParentScreen.State> {
    @Composable
    override fun present(): ParentScreen.State {
        val child = when (screen.initial) {
            InitialChild.A -> NestedAScreen
            InitialChild.B -> NestedBScreen
        }
        return ParentScreen.State(
            child = child,
            eventSink = { event ->
                when (event) {
                    is ParentScreen.Event.NestedNav -> navigator.onNavEvent(event.navEvent)
                }
            }
        )
    }
}
