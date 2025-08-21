package com.bridge.app.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bridge.app.MainViewModel

@Composable
fun HomeScreen(viewModel: MainViewModel, innerPadding: PaddingValues) {
    val prompts = viewModel.prompts.value
    val todayEntry = viewModel.todayEntry.value

    val selectedPrompt = remember(prompts) { prompts.randomOrNull() }
    val textState = remember(todayEntry) { mutableStateOf(todayEntry?.content ?: "") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp)
    ) {
        Text(text = "Memory Bridge", style = androidx.compose.material3.MaterialTheme.typography.headlineMedium)
        Text(text = selectedPrompt?.text ?: "Write anything you like today.")
        OutlinedTextField(
            value = textState.value,
            onValueChange = { textState.value = it },
            modifier = Modifier.fillMaxSize().weight(1f),
            placeholder = { Text("Write here...") }
        )
        Button(onClick = { viewModel.saveToday(selectedPrompt?.id, textState.value) }) {
            Text("Save")
        }
    }
}
