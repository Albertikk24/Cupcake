package com.example.cupcake.adaptive

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.lab7.navigation.AppNavHost
import com.example.lab7.navigation.Routes

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AdaptiveApp() {
    val navController = rememberNavController()
    val currentRoute by navController.currentBackStackEntryAsState()

    val navItems = listOf(
        Triple(Routes.Home, Icons.Default.Home, "Главная"),
        Triple(Routes.Contacts, Icons.Default.Person, "Контакты"),
        Triple(Routes.About, Icons.Default.Info, "О нас"),
        Triple(Routes.ListDetail, Icons.Default.List, "List-detail")
    )

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            navItems.forEach { (route, icon, label) ->
                item(
                    selected = currentRoute?.destination?.route == route.route,
                    onClick = {
                        navController.navigate(route.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(icon, contentDescription = label) },
                    label = { Text(label) }
                )
            }
        }
    ) {
        AppNavHost(navController)
    }
}