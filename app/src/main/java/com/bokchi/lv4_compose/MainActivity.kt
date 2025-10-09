package com.bokchi.lv4_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bokchi.lv4_compose.screen.detail.DetailPresenter
import com.bokchi.lv4_compose.screen.detail.DetailScreen
import com.bokchi.lv4_compose.screen.detail.DetailUi
import com.bokchi.lv4_compose.screen.detail.DetailUiState
import com.bokchi.lv4_compose.screen.home.HomePresenter
import com.bokchi.lv4_compose.screen.home.HomeScreen
import com.bokchi.lv4_compose.screen.home.HomeUi
import com.bokchi.lv4_compose.screen.main.MainPresenter
import com.bokchi.lv4_compose.screen.main.MainScreen
import com.bokchi.lv4_compose.screen.main.MainUi
import com.bokchi.lv4_compose.screen.search.SearchPresenter
import com.bokchi.lv4_compose.screen.search.SearchScreen
import com.bokchi.lv4_compose.screen.search.SearchState
import com.bokchi.lv4_compose.screen.search.SearchUi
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
            .addPresenterFactory(MainPresenter.Factory())
            .addPresenterFactory(HomePresenter.Factory())
            .addPresenterFactory(SearchPresenter.Factory())
            .addPresenterFactory(DetailPresenter.Factory())
            .addUi<MainScreen, MainScreen.State> { state, modifier ->
                MainUi(state, modifier)
            }
            .addUi<HomeScreen, HomeScreen.State> { state, modifier ->
                HomeUi(state, modifier)
            }
            .addUi<SearchScreen, SearchState> { state, modifier ->
                SearchUi(state, modifier)
            }
            .addUi<DetailScreen, DetailUiState> { state, modifier ->
                DetailUi(state, modifier)
            }
            .build()

        setContent {
            LV4_ComposeTheme {
                CircuitCompositionLocals(circuit) {
                    ContentWithOverlays {
                        CircuitContent(screen = MainScreen)
                    }
                }
            }
        }
    }
}
