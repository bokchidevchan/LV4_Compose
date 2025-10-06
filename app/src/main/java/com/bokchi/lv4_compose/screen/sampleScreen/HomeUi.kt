package com.bokchi.lv4_compose.screen.sampleScreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.ui.Ui

object HomeUi : Ui<HomeScreen.State> {
    @Composable
    override fun Content(state: HomeScreen.State, modifier: Modifier) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Button(onClick = { state.eventSink(HomeScreen.Event.AddFavoriteClicked) }) {
                Text("즐겨찾기 추가 화면으로 이동 with UUID")
            }
        }
    }

}
