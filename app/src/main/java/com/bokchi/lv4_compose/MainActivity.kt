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
import com.bokchi.lv4_compose.screen.nested.AnotherScreen
import com.bokchi.lv4_compose.screen.nested.NestedPresenterFactory
import com.bokchi.lv4_compose.screen.nested.ParentScreen
import com.bokchi.lv4_compose.screen.nested.AnotherUi
import com.bokchi.lv4_compose.screen.nested.ParentUi
import com.bokchi.lv4_compose.screen.nested.NestedAUi
import com.bokchi.lv4_compose.screen.nested.NestedAScreen
import com.bokchi.lv4_compose.screen.nested.NestedBUi
import com.bokchi.lv4_compose.screen.nested.NestedBScreen
import com.bokchi.lv4_compose.screen.nested.TakePhotoScreen
import com.bokchi.lv4_compose.screen.nested.TakePhotoUi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val circuit = Circuit.Builder()
            .addPresenterFactory(HomePresenter.Factory())
            .addPresenterFactory(AddFavoritesPresenter.Factory())
            .addPresenterFactory(NestedPresenterFactory())
            .addUi<HomeScreen, HomeScreen.State> { state, modifier -> HomeUi.Content(state, modifier) }
            .addUi<AddFavoritesScreen, AddFavoritesScreen.State> { state, modifier -> AddFavoritesUi.Content(state, modifier) }
            .addUi<ParentScreen, ParentScreen.State> { state, modifier -> ParentUi.Content(state, modifier) }
            .addUi<NestedAScreen, NestedAScreen.State> { state, modifier -> NestedAUi.Content(state, modifier) }
            .addUi<NestedBScreen, NestedBScreen.State> { state, modifier -> NestedBUi.Content(state, modifier) }
            .addUi<TakePhotoScreen, TakePhotoScreen.State> { state, modifier -> TakePhotoUi.Content(state, modifier) }
            .addUi<AnotherScreen, AnotherScreen.State> { state, modifier -> AnotherUi.Content(state, modifier) }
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
