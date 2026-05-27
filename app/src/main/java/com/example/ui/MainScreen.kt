package com.example.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.TextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.QrCodeScanner

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Generate : Screen("generate", "Generate", Icons.Default.Add)
    object Scan : Screen("scan", "Scan", Icons.Default.QrCodeScanner)
    object History : Screen("history", "History", Icons.Default.History)
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val items = listOf(Screen.Generate, Screen.Scan, Screen.History)

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentRoute == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController, startDestination = Screen.Generate.route, modifier = Modifier.padding(innerPadding)) {
            composable(Screen.Generate.route) {
                var text by remember { mutableStateOf("") }
                Column(modifier = Modifier.padding(16.dp)) {
                    TextField(
                        value = text,
                        onValueChange = { text = it },
                        label = { Text("Enter text to generate QR") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(onClick = { /* TODO: Generate QR */ }, modifier = Modifier.padding(top = 16.dp)) {
                        Text("Generate")
                    }
                }
            }
            composable(Screen.Scan.route) { Text("Scan Screen") }
            composable(Screen.History.route) { Text("History Screen") }
        }
    }
}
