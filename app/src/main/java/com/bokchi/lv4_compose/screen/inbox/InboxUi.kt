package com.bokchi.lv4_compose.screen.inbox

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InboxUi(state: InboxScreen.State, modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Inbox") })
        }
    ) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            items(state.emails) { email ->
                ListItem(
                    headlineContent = { Text(email.subject) },
                    supportingContent = { Text(email.sender) },
                    overlineContent = { Text(email.timestamp) },
                    modifier = Modifier
                        .padding(vertical = 4.dp)
                        .clickable { state.eventSink(InboxScreen.Event.EmailClicked(email.id)) }
                )
            }
        }
    }
}

