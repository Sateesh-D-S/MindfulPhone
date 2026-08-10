package com.calmsprout.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.calmsprout.app.ui.screens.dashboard.ParentDashboardScreen
import com.calmsprout.app.ui.screens.onboarding.WelcomeScreen
import com.calmsprout.app.ui.screens.onboarding.WhyMindfulPhoneScreen
import com.calmsprout.app.ui.screens.splash.SplashScreen

/**
 * Root Navigation Graph setting up the screens and their transitions.
 */
@Composable
fun CalmSproutNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        modifier = modifier
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToWelcome = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onGetStarted = {
                    navController.navigate(Screen.WhyMindfulPhone.route)
                }
            )
        }
        composable(Screen.WhyMindfulPhone.route) {
            WhyMindfulPhoneScreen(
                onNext = {
                    navController.navigate(Screen.ParentDashboard.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.ParentDashboard.route) {
            ParentDashboardScreen()
        }
    }
}
