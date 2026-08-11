package com.calmsprout.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.calmsprout.app.ui.screens.dashboard.MainScaffold
import com.calmsprout.app.ui.screens.kidsmode.KidsModeHomeScreen
import com.calmsprout.app.ui.screens.onboarding.AllSetScreen
import com.calmsprout.app.ui.screens.onboarding.AlmostDoneScreen
import com.calmsprout.app.ui.screens.onboarding.ChooseAvatarScreen
import com.calmsprout.app.ui.screens.onboarding.CreateChildProfileScreen
import com.calmsprout.app.ui.screens.onboarding.CreateParentPinScreen
import com.calmsprout.app.ui.screens.onboarding.SelectAllowedAppsScreen
import com.calmsprout.app.ui.screens.onboarding.WelcomeScreen
import com.calmsprout.app.ui.screens.onboarding.WhyMindfulPhoneScreen
import com.calmsprout.app.ui.screens.splash.SplashScreen

private const val PARENT_NAME = "Devaki"

/**
 * Root Navigation Graph setting up the screens and their transitions.
 *
 * Child profile details collected during onboarding are held here as lifted state and
 * threaded through the later steps, since no persistence layer exists yet.
 */
@Composable
fun CalmSproutNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    var childName by remember { mutableStateOf("") }
    var childAge by remember { mutableIntStateOf(0) }
    var childAvatarRes by remember { mutableIntStateOf(0) }
    var kidsModeChildName by remember { mutableStateOf("") }

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        modifier = modifier
    ) {
        introDestinations(navController)
        profileSetupDestinations(
            navController = navController,
            childName = { childName },
            onProfileCreated = { name, age ->
                childName = name
                childAge = age
            },
            onAvatarChosen = { avatarRes -> childAvatarRes = avatarRes }
        )
        mainDestinations(
            navController = navController,
            kidsModeChildName = { kidsModeChildName },
            onLaunchKidsMode = { name -> kidsModeChildName = name }
        )
    }
}

private fun NavGraphBuilder.introDestinations(navController: NavHostController) {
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
                navController.navigate(Screen.CreateParentPin.route)
            }
        )
    }
    composable(Screen.CreateParentPin.route) {
        CreateParentPinScreen(
            onPinCreated = {
                navController.navigate(Screen.CreateChildProfile.route)
            }
        )
    }
}

private fun NavGraphBuilder.profileSetupDestinations(
    navController: NavHostController,
    childName: () -> String,
    onProfileCreated: (name: String, age: Int) -> Unit,
    onAvatarChosen: (avatarRes: Int) -> Unit
) {
    composable(Screen.CreateChildProfile.route) {
        CreateChildProfileScreen(
            onProfileCreated = { name, age ->
                onProfileCreated(name, age)
                navController.navigate(Screen.ChooseAvatar.route)
            }
        )
    }
    composable(Screen.ChooseAvatar.route) {
        ChooseAvatarScreen(
            childName = childName(),
            onAvatarChosen = { avatarRes ->
                onAvatarChosen(avatarRes)
                navController.navigate(Screen.SelectAllowedApps.route)
            }
        )
    }
    composable(Screen.SelectAllowedApps.route) {
        SelectAllowedAppsScreen(
            childName = childName(),
            onNext = {
                navController.navigate(Screen.AlmostDone.route)
            }
        )
    }
    composable(Screen.AlmostDone.route) {
        AlmostDoneScreen(
            onGrantPermissions = {
                navController.navigate(Screen.AllSet.route)
            }
        )
    }
    composable(Screen.AllSet.route) {
        AllSetScreen(
            onGoToDashboard = {
                navController.navigate(Screen.ParentDashboard.route) {
                    popUpTo(Screen.Welcome.route) { inclusive = true }
                }
            }
        )
    }
}

private fun NavGraphBuilder.mainDestinations(
    navController: NavHostController,
    kidsModeChildName: () -> String,
    onLaunchKidsMode: (name: String) -> Unit
) {
    composable(Screen.ParentDashboard.route) {
        MainScaffold(
            parentName = PARENT_NAME,
            onLaunchKidsMode = { child ->
                onLaunchKidsMode(child.name)
                navController.navigate(Screen.KidsModeHome.route)
            }
        )
    }
    composable(Screen.KidsModeHome.route) {
        KidsModeHomeScreen(
            childName = kidsModeChildName(),
            onParentAreaClick = {
                navController.navigate(Screen.ParentDashboard.route) {
                    popUpTo(Screen.ParentDashboard.route) { inclusive = true }
                }
            }
        )
    }
}
