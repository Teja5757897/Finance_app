package com.example.elite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.elite.frontScreen.EditableHomeScreen
import com.example.elite.frontScreen.LoginScreen
import com.example.elite.frontScreen.SignupScreen
import com.example.elite.ui.MoneyToolsScreen
import com.example.elite.ui.SettingsScreen
import com.example.elite.ui.theme.EliteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val authViewModel: AuthViewModel by viewModels()
        val chatViewModel: ChatViewModel by viewModels()

        setContent {
            EliteTheme {
                MainApp(authViewModel, chatViewModel)
            }
        }
    }
}

@Composable
fun MainApp(authViewModel: AuthViewModel, chatViewModel: ChatViewModel) {
    val navController = rememberNavController()
    val authState by authViewModel.authState.observeAsState(AuthState.Loading)

    when (authState) {
        is AuthState.Loading -> {
            Surface(modifier = Modifier.fillMaxSize()) {
                CircularProgressIndicator(modifier = Modifier.padding(32.dp))
            }
        }

        is AuthState.Unauthenticated -> {
            AuthNavHost(navController, authViewModel)
        }

        is AuthState.Authenticated -> {
            BottomNavApp(navController, chatViewModel, authViewModel)
        }

        is AuthState.Error -> {
            Text(
                text = (authState as AuthState.Error).message,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Composable
fun AuthNavHost(navController: NavHostController, authViewModel: AuthViewModel) {
    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginScreen(navController, authViewModel) }
        composable("signup") { SignupScreen(navController, authViewModel) }
    }
}

@Composable
fun BottomNavApp(
    navController: NavHostController,
    chatViewModel: ChatViewModel,
    authViewModel: AuthViewModel
) {
    val bottomNavItems = listOf(
        BottomNavItem("Home", Icons.Default.Home, "home"),
        BottomNavItem("Chatbot", Icons.AutoMirrored.Filled.Chat, "chatbot"),
        BottomNavItem("Money Tools", Icons.Default.AttachMoney, "moneytools"),
        BottomNavItem("Settings", Icons.Default.Settings, "settings")
    )

    Scaffold(
        bottomBar = { BottomNavigationBar(navController, bottomNavItems) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") { EditableHomeScreen() }
            composable("chatbot") { ChatPage(viewModel = chatViewModel) }
            composable("moneytools") { MoneyToolsScreen(navController) }
            composable("settings") { SettingsScreen(navController) }
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController, items: List<BottomNavItem>) {
    var selectedIndex by remember { mutableStateOf(0) }

    NavigationBar {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedIndex == index,
                onClick = {
                    selectedIndex = index
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(item.icon, contentDescription = item.name) },
                label = { Text(item.name) }
            )
        }
    }
}

data class BottomNavItem(
    val name: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val route: String
)
