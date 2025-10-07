package com.bokchi.lv4_compose.screen.nested

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.slack.circuit.foundation.CircuitContent
import com.slack.circuit.runtime.ui.Ui

object ParentUi : Ui<ParentScreen.State> {
    @Composable
    override fun Content(state: ParentScreen.State, modifier: Modifier) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircuitContent(
                screen = state.child,
                onNavEvent = { navEvent ->
                    state.eventSink(ParentScreen.Event.NestedNav(navEvent))
                }
            )
        }
    }
}
