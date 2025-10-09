package com.bokchi.lv4_compose.screen.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.bokchi.lv4_compose.screen.home.HomeScreen
import com.bokchi.lv4_compose.screen.search.SearchScreen
import com.bokchi.lv4_compose.screen.mail.MailScreen
import com.bokchi.lv4_compose.screen.setting.SettingScreen
import com.slack.circuit.backstack.rememberSaveableBackStack
import com.slack.circuit.foundation.NavigableCircuitContent
import com.slack.circuit.foundation.rememberCircuitNavigator

@Composable
fun MainUi(state: MainScreen.State, modifier: Modifier = Modifier) {

    val backStack = rememberSaveableBackStack(HomeScreen)
    val navigator = rememberCircuitNavigator(backStack)

    // 탭 변경 시 내부 내비게이터로 화면 전환 처리
    LaunchedEffect(state.selectedTab) {
        when (state.selectedTab) {
            MainTab.Home -> navigator.resetRoot(HomeScreen)
            MainTab.Search -> navigator.resetRoot(SearchScreen)
            MainTab.Mail -> navigator.resetRoot(MailScreen)
            MainTab.Setting -> navigator.resetRoot(SettingScreen)
        }
    }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = state.selectedTab == MainTab.Home,
                    onClick = { state.eventSink(MainScreen.Event.TabSelected(MainTab.Home)) },
                    icon = { Icon(Icons.Filled.Home, contentDescription = null) },
                    label = { Text("홈") }
                )
                NavigationBarItem(
                    selected = state.selectedTab == MainTab.Search,
                    onClick = { state.eventSink(MainScreen.Event.TabSelected(MainTab.Search)) },
                    icon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    label = { Text("검색") }
                )
                NavigationBarItem(
                    selected = state.selectedTab == MainTab.Mail,
                    onClick = { state.eventSink(MainScreen.Event.TabSelected(MainTab.Mail)) },
                    icon = { Icon(Icons.Filled.Email, contentDescription = null) },
                    label = { Text("메일") }
                )
                NavigationBarItem(
                    selected = state.selectedTab == MainTab.Setting,
                    onClick = { state.eventSink(MainScreen.Event.TabSelected(MainTab.Setting)) },
                    icon = { Icon(Icons.Filled.Settings, contentDescription = null) },
                    label = { Text("설정") }
                )
            }
        }
    ) { padding ->
        NavigableCircuitContent(
            navigator = navigator,
            backStack = backStack,
            modifier = Modifier.padding(padding)
        )
    }
}
