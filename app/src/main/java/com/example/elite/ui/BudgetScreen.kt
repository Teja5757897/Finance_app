package com.example.elite.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import kotlin.math.max

@Composable
fun BudgetScreen() {
    var limit by remember { mutableStateOf(5000f) }
    var spent by remember { mutableStateOf(1200f) }
    var inputLimit by remember { mutableStateOf(limit.toString()) }
    var inputSpent by remember { mutableStateOf(spent.toString()) }

    val remaining = max(limit - spent, 0f)
    val progress = (spent / limit).coerceIn(0f, 1f)

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Monthly Budget", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = inputLimit,
            onValueChange = {
                inputLimit = it
                limit = it.toFloatOrNull() ?: limit
            },
            label = { Text("Budget Limit") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = inputSpent,
            onValueChange = {
                inputSpent = it
                spent = it.toFloatOrNull() ?: spent
            },
            label = { Text("Amount Spent") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Remaining: ₹${"%.2f".format(remaining)}", style = MaterialTheme.typography.bodyLarge)
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )
        Text("${(progress * 100).toInt()}% used", style = MaterialTheme.typography.bodySmall)

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            spent += 500f
            inputSpent = spent.toString()
        }) {
            Text("Add ₹500 Expense")
        }
    }
}