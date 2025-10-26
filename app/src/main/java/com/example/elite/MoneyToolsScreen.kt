package com.example.elite.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun MoneyToolsScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Money Tools", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        ToolItem("Budget", "Set daily, weekly, monthly limits", Icons.Default.BarChart) {
            navController.navigate("budget")
        }
        ToolItem("Savings", "Track goals and progress", Icons.Default.Savings) {
            navController.navigate("savings")
        }
        ToolItem("Debt", "Manage payments and interest", Icons.Default.MoneyOff) {
            navController.navigate("debt")
        }
        ToolItem("Challenge", "Build savings streaks", Icons.Default.EmojiEvents) {
            navController.navigate("challenge")
        }
    }
}

@Composable
fun ToolItem(title: String, subtitle: String, icon: ImageVector, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.Start
    ) {
        Icon(icon, contentDescription = title, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}