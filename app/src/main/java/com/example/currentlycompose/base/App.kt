package com.example.currentlycompose.base

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.currentlycompose.screens.authentication.MobileInputScreen
import com.example.currentlycompose.onboarding.OnboardingStep
import com.example.currentlycompose.screens.Practice
import com.example.currentlycompose.utils.AppRoutes

@Composable
fun App() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.PRACTICE_ROUTE.route
    ) {

        composable(AppRoutes.PRACTICE_ROUTE.route) {
            Practice(navController)
        }

        composable(AppRoutes.ROUTE_ONBOARDING.route) {
            OnboardingStep(navController)
        }

        composable(AppRoutes.ROUTE_AUTH_MOBILE_INPUT.route) {
            MobileInputScreen(navController)
        }

    }
}