package com.bokchi.lv4_compose.screen.setting

import androidx.compose.runtime.Composable
import com.bokchi.lv4_compose.ui.theme.LocalAppThemeController
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen

class SettingPresenter(
    private val navigator: Navigator
) : Presenter<SettingScreen.State> {

    @Composable
    override fun present(): SettingScreen.State {
        val controller = LocalAppThemeController.current
        return SettingScreen.State(
            isDarkMode = controller.isDarkMode,
            eventSink = { event ->
                when (event) {
                    is SettingScreen.Event.ToggleDarkMode -> controller.setDarkMode(event.enabled)
                }
            }
        )
    }

    class Factory : Presenter.Factory {
        override fun create(screen: Screen, navigator: Navigator, context: CircuitContext): Presenter<*>? =
            if (screen is SettingScreen) SettingPresenter(navigator) else null
    }
}

