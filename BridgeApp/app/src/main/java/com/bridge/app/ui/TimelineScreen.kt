package com.bridge.app.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import com.bridge.app.MainViewModel

@Composable
fun TimelineScreen(viewModel: MainViewModel, innerPadding: PaddingValues) {
    val entries = viewModel.entries.value
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = innerPadding) {
        items(entries) { entry ->
            val date = LocalDate.ofEpochDay(entry.epochDay)
            ListItem(
                headlineContent = { Text(date.toString()) },
                supportingContent = { Text(entry.content.take(120)) }
            )
        }
    }
}
