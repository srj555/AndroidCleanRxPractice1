package com.bridge.app.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bridge.app.MainViewModel

@Composable
fun PromptsScreen(viewModel: MainViewModel, innerPadding: PaddingValues) {
    val prompts = viewModel.prompts.value
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = innerPadding) {
        items(prompts) { prompt ->
            ListItem(
                headlineContent = { Text(prompt.text) },
                supportingContent = { Text(prompt.category) }
            )
        }
    }
}
