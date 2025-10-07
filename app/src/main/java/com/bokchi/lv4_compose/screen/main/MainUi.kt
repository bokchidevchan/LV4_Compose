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
import androidx.compose.ui.Modifier
import com.bokchi.lv4_compose.screen.home.HomeUi
import com.bokchi.lv4_compose.screen.mail.MailUi
import com.bokchi.lv4_compose.screen.search.SearchUi
import com.bokchi.lv4_compose.screen.setting.SettingUi

@Composable
fun MainUi(state: MainScreen.State, modifier: Modifier = Modifier) {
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
        when (state.selectedTab) {
            MainTab.Home -> HomeUi(Modifier.padding(padding))
            MainTab.Search -> SearchUi(Modifier.padding(padding))
            MainTab.Mail -> MailUi(Modifier.padding(padding))
            MainTab.Setting -> SettingUi(Modifier.padding(padding))
        }
    }
}

