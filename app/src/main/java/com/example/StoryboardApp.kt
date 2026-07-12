package com.example

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.ui.screens.AssetsScreen
import com.example.ui.screens.ScriptScreen
import com.example.ui.screens.StoryboardScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryboardApp() {
    val navController = rememberNavController()
    val viewModel: MainViewModel = viewModel()
    
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route ?: "script"

    val tabs = listOf("script" to "1. SCRIPT", "assets" to "2. ASSETS", "storyboard" to "3. STORYBOARD")

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = { Text("Storyboard Director AI") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        titleContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
                TabRow(selectedTabIndex = tabs.indexOfFirst { it.first == currentRoute }.coerceAtLeast(0)) {
                    tabs.forEach { (route, title) ->
                        Tab(
                            selected = currentRoute == route,
                            onClick = {
                                navController.navigate(route) {
                                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            text = { Text(title) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "script",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("script") {
                ScriptScreen(viewModel, onNavigateToAssets = {
                    navController.navigate("assets")
                })
            }
            composable("assets") {
                AssetsScreen(viewModel, onNavigateToStoryboard = {
                    navController.navigate("storyboard")
                })
            }
            composable("storyboard") {
                StoryboardScreen(viewModel)
            }
        }
    }
}
