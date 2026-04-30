package dev.forsythe.aimindspace.core.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import dev.forsythe.aimindspace.feature.home.HomeScreen

@Composable
fun AppNavGraph(
    startDestination: Any,
    navController: NavHostController,
) {

    NavHost(
            navController = navController,
            startDestination = startDestination
    ){

        composable<AppRoutes.Home> {
            HomeScreen()
        }

    }
}