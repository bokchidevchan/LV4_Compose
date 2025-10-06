package com.bokchi.lv4_compose.screen.sampleScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.slack.circuit.runtime.ui.Ui

object AddFavoritesUi : Ui<AddFavoritesScreen.State> {
    @Composable
    override fun Content(state: AddFavoritesScreen.State, modifier: Modifier) {
        Box(
            modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator()
                }
                state.data != null -> {
                    Column(
                        Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("✅ ${state.data}")
                        Spacer(Modifier.height(20.dp))
                        Button(onClick = { state.eventSink(AddFavoritesScreen.Event.BackClicked) }) {
                            Text("뒤로가기")
                        }
                    }
                }
                else -> {
                    Text("❌ 데이터가 없습니다.")
                }
            }
        }
    }
}
