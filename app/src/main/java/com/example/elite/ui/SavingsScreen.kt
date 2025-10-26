package com.example.elite.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import kotlin.math.min

@Composable
fun SavingsScreen() {
    var goal by remember { mutableStateOf(10000f) }
    var saved by remember { mutableStateOf(3200f) }
    var inputGoal by remember { mutableStateOf(goal.toString()) }
    var inputSaved by remember { mutableStateOf(saved.toString()) }

    val progress = (saved / goal).coerceIn(0f, 1f)

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Savings Goal", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = inputGoal,
            onValueChange = {
                inputGoal = it
                goal = it.toFloatOrNull() ?: goal
            },
            label = { Text("Goal Amount") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = inputSaved,
            onValueChange = {
                inputSaved = it
                saved = it.toFloatOrNull() ?: saved
            },
            label = { Text("Amount Saved") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Progress: ₹${"%.2f".format(saved)} of ₹${"%.2f".format(goal)}", style = MaterialTheme.typography.bodyLarge)
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        Text("${(progress * 100).toInt()}% saved", style = MaterialTheme.typography.bodySmall)
    }
}