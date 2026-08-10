package com.calmsprout.app.navigation

/**
 * Represents the navigation destinations of the application.
 */
sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Welcome : Screen("welcome")
    data object WhyMindfulPhone : Screen("why_mindful_phone")
    data object ParentDashboard : Screen("parent_dashboard")
}
