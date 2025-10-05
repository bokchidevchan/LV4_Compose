package com.bokchi.lv4_compose.mvvm.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.livedata.observeAsState
import com.bokchi.lv4_compose.mvvm.viewmodel.CounterViewModel
import com.bokchi.lv4_compose.ui.theme.LV4_ComposeTheme

@Composable
fun MainScreen(viewModel: CounterViewModel = viewModel()) {
    // LiveData → Compose State로 변환
    val count by viewModel.count.observeAsState(0)

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Count: $count", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Button(onClick = { viewModel.decrease() }) { Text("-") }
            Spacer(modifier = Modifier.width(16.dp))
            Button(onClick = { viewModel.increase() }) { Text("+") }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainScreenPreview() {
    LV4_ComposeTheme {
        MainScreen()
    }
}
