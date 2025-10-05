package com.bokchi.lv4_compose

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bokchi.lv4_compose.ui.theme.LV4_ComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LV4_ComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    EntryScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun EntryScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "패턴 샘플 홈")
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            context.startActivity(
                Intent(
                    context,
                    com.bokchi.lv4_compose.mvvm.ui.MainActivity::class.java
                )
            )
        }) {
            Text("MVVM 샘플 열기")
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            context.startActivity(
                Intent(
                    context,
                    com.bokchi.lv4_compose.mvi.ui.MviActivity::class.java
                )
            )
        }) {
            Text("MVI 샘플 열기")
        }
        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            context.startActivity(
                Intent(
                    context,
                    com.bokchi.lv4_compose.circuit.counter.CircuitActivity::class.java
                )
            )
        }) {
            Text("Circuit 샘플 열기")
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LV4_ComposeTheme {
        Greeting("Android")
    }
}