package com.bokchi.lv4_compose.screen.nested

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.slack.circuit.runtime.ui.Ui

object TakePhotoUi : Ui<TakePhotoScreen.State> {
    @Composable
    override fun Content(state: TakePhotoScreen.State, modifier: Modifier) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("📷 Take a photo example")
                Button(onClick = state.onTakePhoto) { Text("Shoot & Return Result") }
            }
        }
    }
}
