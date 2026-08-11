package com.calmsprout.app.navigation

/**
 * Represents the navigation destinations of the application.
 */
sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Welcome : Screen("welcome")
    data object WhyMindfulPhone : Screen("why_mindful_phone")
    data object CreateParentPin : Screen("create_parent_pin")
    data object CreateChildProfile : Screen("create_child_profile")
    data object ChooseAvatar : Screen("choose_avatar")
    data object SelectAllowedApps : Screen("select_allowed_apps")
    data object AlmostDone : Screen("almost_done")
    data object AllSet : Screen("all_set")
    data object ParentDashboard : Screen("parent_dashboard")
    data object KidsModeHome : Screen("kids_mode_home")
}
