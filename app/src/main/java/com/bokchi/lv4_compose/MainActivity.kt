package com.bokchi.lv4_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bokchi.lv4_compose.data.EmailRepository
import com.bokchi.lv4_compose.screen.inbox.InboxScreen
import com.bokchi.lv4_compose.screen.inbox.InboxPresenter
import com.bokchi.lv4_compose.screen.inbox.InboxUi
import com.bokchi.lv4_compose.screen.detail.DetailScreen
import com.bokchi.lv4_compose.screen.detail.DetailPresenter
import com.bokchi.lv4_compose.screen.detail.DetailUi
import com.bokchi.lv4_compose.ui.theme.LV4_ComposeTheme
import com.slack.circuit.foundation.Circuit
import com.slack.circuit.foundation.CircuitCompositionLocals
import com.slack.circuit.foundation.NavigableCircuitContent
import com.slack.circuit.foundation.rememberCircuitNavigator
import com.slack.circuit.backstack.rememberSaveableBackStack

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val emailRepo = EmailRepository()

        val circuit = Circuit.Builder()
            .addPresenterFactory(InboxPresenter.Factory(emailRepo))
            .addPresenterFactory(DetailPresenter.Factory(emailRepo))
            .addUi<InboxScreen, InboxScreen.State> { state, modifier -> InboxUi(state, modifier) }
            .addUi<DetailScreen, DetailScreen.State> { state, modifier -> DetailUi(state, modifier) }
            .build()

        setContent {
            LV4_ComposeTheme {
                val backStack = rememberSaveableBackStack(root = InboxScreen)
                val navigator = rememberCircuitNavigator(backStack)

                CircuitCompositionLocals(circuit) {
                    NavigableCircuitContent(navigator = navigator, backStack = backStack)
                }
            }
        }
    }
}
