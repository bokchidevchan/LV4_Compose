package com.bokchi.lv4_compose.screen.sampleScreen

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
import com.slack.circuit.runtime.ui.Ui

object HomeUi : Ui<HomeScreen.State> {
    @Composable
    override fun Content(state: HomeScreen.State, modifier: Modifier) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Button(onClick = { state.eventSink(HomeScreen.Event.AddFavoriteClicked) }) {
                    Text("즐겨찾기 추가 화면으로 이동 with UUID")
                }
                Spacer(Modifier.height(16.dp))
                Button(onClick = { state.eventSink(HomeScreen.Event.NestedExampleClicked) }) {
                    Text("Nested Navigation 예제로 이동")
                }
            }
        }
    }

}
