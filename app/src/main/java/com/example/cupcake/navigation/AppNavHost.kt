package com.example.lab7.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.lab7.adaptive.ListDetailScreen
import com.example.lab7.screens.AboutScreen
import com.example.lab7.screens.ContactsScreen
import com.example.lab7.screens.HomeScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.Home.route
    ) {
        composable(Routes.Home.route) {
            HomeScreen(onNavigate = { route -> navController.navigate(route) })
        }
        composable(Routes.Contacts.route) {
            ContactsScreen(
                onBack = { navController.popBackStack() },
                onHome = {
                    navController.navigate(Routes.Home.route) {
                        // очистка стека до стартового экрана
                        popUpTo(navController.graph.findStartDestination().id) {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(Routes.About.route) {
            AboutScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.ListDetail.route) {
            ListDetailScreen()
        }
    }
}