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
fun DebtScreen() {
    var totalDebt by remember { mutableStateOf(15000f) }
    var paid by remember { mutableStateOf(4000f) }
    var inputDebt by remember { mutableStateOf(totalDebt.toString()) }
    var inputPaid by remember { mutableStateOf(paid.toString()) }

    val remaining = max(totalDebt - paid, 0f)
    val progress = (paid / totalDebt).coerceIn(0f, 1f)

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Debt Tracker", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = inputDebt,
            onValueChange = {
                inputDebt = it
                totalDebt = it.toFloatOrNull() ?: totalDebt
            },
            label = { Text("Total Debt") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = inputPaid,
            onValueChange = {
                inputPaid = it
                paid = it.toFloatOrNull() ?: paid
            },
            label = { Text("Amount Paid") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Remaining: ₹${"%.2f".format(remaining)}", style = MaterialTheme.typography.bodyLarge)
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )


        Text("${(progress * 100).toInt()}% paid", style = MaterialTheme.typography.bodySmall)
    }
}