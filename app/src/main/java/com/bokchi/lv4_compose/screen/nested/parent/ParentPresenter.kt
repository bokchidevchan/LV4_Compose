package com.bokchi.lv4_compose.screen.nested

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.slack.circuit.foundation.rememberAnsweringNavigator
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

        var photoUri by remember { mutableStateOf<String?>(null) }

        val answeringNavigator = rememberAnsweringNavigator<TakePhotoScreen.Result>(navigator) { result ->
            photoUri = result.uri
        }

        return ParentScreen.State(
            child = child,
            photoUri = photoUri,
            onTakePhotoClick = { answeringNavigator.goTo(TakePhotoScreen) },
            eventSink = { event ->
                when (event) {
                    is ParentScreen.Event.NestedNav -> navigator.onNavEvent(event.navEvent)
                }
            }
        )
    }
}
