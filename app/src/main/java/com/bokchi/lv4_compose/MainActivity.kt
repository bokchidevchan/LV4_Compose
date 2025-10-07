package com.bokchi.lv4_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bokchi.lv4_compose.category.CategoryScreen
import com.bokchi.lv4_compose.category.CategoryState
import com.bokchi.lv4_compose.category.CategoryPresenter
import com.bokchi.lv4_compose.category.CategoryUi
import com.bokchi.lv4_compose.ui.theme.LV4_ComposeTheme
import com.slack.circuit.foundation.Circuit
import com.slack.circuit.foundation.CircuitCompositionLocals
import com.slack.circuit.foundation.CircuitContent
import com.slack.circuit.overlay.ContentWithOverlays

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val circuit = Circuit.Builder()
            .addPresenterFactory(CategoryPresenter.Factory())
            .addUi<CategoryScreen, CategoryState> { state, modifier -> CategoryUi(state, modifier) }
            .build()

        setContent {
            LV4_ComposeTheme {
                CircuitCompositionLocals(circuit) {
                    ContentWithOverlays {
                        CircuitContent(screen = CategoryScreen)
                    }
                }
            }
        }
    }
}
