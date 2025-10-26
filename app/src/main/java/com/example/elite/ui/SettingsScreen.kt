package com.example.elite.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun SettingsScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Text("Settings", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        SettingsItem("Wallet Settings", "Categories, Currency, Initial Balance", Icons.Default.AccountBalanceWallet) {
            navController.navigate("walletSettings")
        }
        SettingsItem("Account Settings", "Language, Export/Import CSV", Icons.Default.Settings) {
            navController.navigate("accountSettings")
        }
        SettingsItem("Enjoy Elite Premium", "", Icons.Default.Star) {
            navController.navigate("premium")
        }
        SettingsItem("Feature Request", "", Icons.Default.Feedback) {
            navController.navigate("featureRequest")
        }
        SettingsItem("Contact Us", "", Icons.Default.Email) {
            navController.navigate("contact")
        }
        SettingsItem("Terms of Service", "", Icons.Default.Description) {
            navController.navigate("terms")
        }
        SettingsItem("Privacy Policy", "", Icons.Default.Lock) {
            navController.navigate("privacy")
        }
    }
}

@Composable
fun SettingsItem(title: String, subtitle: String, icon: ImageVector, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = title, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(title, style = MaterialTheme.typography.titleSmall)
            if (subtitle.isNotEmpty()) {
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// Detail screens
@Composable fun WalletSettingsScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("💼 Wallet Settings", style = MaterialTheme.typography.titleLarge)
        Text("Manage categories, currency, and initial balance.")
    }
}

@Composable fun AccountSettingsScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("🌐 Account Settings", style = MaterialTheme.typography.titleLarge)
        Text("Change language, export/import CSV.")
    }
}

@Composable fun PremiumScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("⭐ Elite Premium", style = MaterialTheme.typography.titleLarge)
        Text("Unlock exclusive features and tools.")
    }
}

@Composable fun FeatureRequestScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("💡 Feature Request", style = MaterialTheme.typography.titleLarge)
        Text("Tell us what you'd love to see in Elite.")
    }
}

@Composable fun ContactScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("📧 Contact Us", style = MaterialTheme.typography.titleLarge)
        Text("Reach us at: elite.support@example.com")
    }
}

@Composable fun TermsScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("📜 Terms of Service", style = MaterialTheme.typography.titleLarge)
        Text("Here are the terms governing Elite usage.")
    }
}

@Composable fun PrivacyScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("🔒 Privacy Policy", style = MaterialTheme.typography.titleLarge)
        Text("Your data is safe. Here's how we protect it.")
    }
}
