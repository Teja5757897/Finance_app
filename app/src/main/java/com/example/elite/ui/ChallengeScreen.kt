package com.example.elite.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun ChallengeScreen() {
    var streak by remember { mutableStateOf(5) }
    var dailySave by remember { mutableStateOf(100f) }
    var inputSave by remember { mutableStateOf(dailySave.toString()) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Savings Challenge", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = inputSave,
            onValueChange = {
                inputSave = it
                dailySave = it.toFloatOrNull() ?: dailySave
            },
            label = { Text("Daily Save Amount") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Current Streak: $streak days", style = MaterialTheme.typography.bodyLarge)
        Text("Total Saved: ₹${"%.2f".format(streak * dailySave)}", style = MaterialTheme.typography.bodyMedium)

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Button(onClick = {
                streak += 1
            }) {
                Text("Mark Saved Today")
            }
            Button(onClick = {
                streak = 0
            }) {
                Text("Reset Streak")
            }
        }
    }
}