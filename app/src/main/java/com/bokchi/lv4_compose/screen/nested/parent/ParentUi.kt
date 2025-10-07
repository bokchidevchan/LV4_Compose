package com.bokchi.lv4_compose.screen.nested

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.slack.circuit.foundation.CircuitContent
import com.slack.circuit.runtime.ui.Ui

object ParentUi : Ui<ParentScreen.State> {
    @Composable
    override fun Content(state: ParentScreen.State, modifier: Modifier) {
        Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {

            Spacer(Modifier.height(66.dp))
            Text(text = "Selected Photo: ${state.photoUri ?: "없음"}")
            Spacer(Modifier.height(12.dp))
            Button(onClick = state.onTakePhotoClick) { Text("📷 사진 찍기") }
            Spacer(Modifier.height(24.dp))

            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircuitContent(
                    screen = state.child,
                    onNavEvent = { navEvent ->
                        state.eventSink(ParentScreen.Event.NestedNav(navEvent))
                    }
                )

            }


        }
    }
}
