package com.example.navigationapp.ui

import HomeScreen
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

enum class AppScreen {
    Home,
    BusinessCard
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppScreen.Home.name
    ) {
        // Home page → Scrollable list
        composable(AppScreen.Home.name) {
            HomeScreen(
                onNextClick = { navController.navigate(AppScreen.BusinessCard.name) }
            )
        }

        // Second page → Business card
        composable(AppScreen.BusinessCard.name) {
            BusinessCardScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
