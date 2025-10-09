package com.bokchi.lv4_compose.screen.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchUi(state: SearchState, modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("검색") },
                actions = {
                    IconButton(onClick = { state.eventSink(SearchState.Event.FilterClick) }) {
                        Icon(Icons.Default.FilterList, contentDescription = "Filter")
                    }
                },
                windowInsets = WindowInsets(0)
            )
        },
        contentWindowInsets = WindowInsets(0)
    ) { padding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = state.query,
                onValueChange = { state.eventSink(SearchState.Event.QueryChanged(it)) },
                label = { Text("검색어를 입력하세요") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))
            Text(
                text = "현재 필터: ${state.selectedFilter}",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(Modifier.height(16.dp))
            when {
                state.isLoading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                state.results.isEmpty() -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("검색 결과가 여기에 표시됩니다 🔍")
                    }
                }
                else -> {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(state.results) { email ->
                            ListItem(
                                headlineContent = { Text(email.title) },
                                supportingContent = { Text(email.content) },
                                modifier = Modifier.clickable { state.eventSink(SearchState.Event.EmailClicked(email)) }
                            )
                            HorizontalDivider()
                        }
                    }
                }
            }
        }
    }
}
