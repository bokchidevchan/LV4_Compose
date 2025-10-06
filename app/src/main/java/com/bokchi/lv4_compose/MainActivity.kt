package com.bokchi.lv4_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bokchi.lv4_compose.ui.theme.LV4_ComposeTheme
import com.slack.circuit.foundation.Circuit
import com.slack.circuit.foundation.CircuitCompositionLocals
import com.slack.circuit.backstack.rememberSaveableBackStack
import com.bokchi.lv4_compose.screen.sampleScreen.HomeScreen
import com.bokchi.lv4_compose.screen.sampleScreen.HomePresenter
import com.bokchi.lv4_compose.screen.sampleScreen.HomeUi
import com.bokchi.lv4_compose.screen.sampleScreen.AddFavoritesPresenter
import com.bokchi.lv4_compose.screen.sampleScreen.AddFavoritesScreen
import com.bokchi.lv4_compose.screen.sampleScreen.AddFavoritesUi
import com.slack.circuit.foundation.NavigableCircuitContent
import com.slack.circuit.foundation.rememberCircuitNavigator

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val circuit = Circuit.Builder()
            // sampleScreen: Home / AddFavorites 등록
            .addPresenterFactory(HomePresenter.Factory())
            .addPresenterFactory(AddFavoritesPresenter.Factory())
            .addUi<HomeScreen, HomeScreen.State> { state, modifier ->
                HomeUi.Content(state, modifier)
            }
            .addUi<AddFavoritesScreen, AddFavoritesScreen.State> { state, modifier ->
                AddFavoritesUi.Content(state, modifier)
            }
            .build()

        setContent {
            LV4_ComposeTheme {
                CircuitCompositionLocals(circuit) {

                    val backstack = rememberSaveableBackStack(root = HomeScreen)
                    val navigator = rememberCircuitNavigator(backstack)

                    NavigableCircuitContent(navigator, backstack)
                }
            }
        }
    }
}
