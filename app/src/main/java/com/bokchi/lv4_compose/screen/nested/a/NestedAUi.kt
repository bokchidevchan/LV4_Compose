package com.bokchi.lv4_compose.screen.nested

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.slack.circuit.runtime.ui.Ui

object NestedAUi : Ui<NestedAScreen.State> {
    @Composable
    override fun Content(state: NestedAScreen.State, modifier: Modifier) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("This is Nested Screen A")
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = state.onGoNext) { Text("Go to Another Screen →") }
                Spacer(modifier = Modifier.height(12.dp))
                Button(onClick = state.onResetRoot) { Text("Reset Root to Parent (to B)") }
            }
        }
    }
}

