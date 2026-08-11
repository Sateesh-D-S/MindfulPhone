package com.calmsprout.app.ui.screens.dashboard

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.calmsprout.app.ui.components.MainBottomNavBar
import com.calmsprout.app.ui.components.MainTab

@Composable
fun MainScaffold(
    parentName: String,
    onLaunchKidsMode: (ChildProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(MainTab.HOME) }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            MainBottomNavBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { contentPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
        ) {
            when (selectedTab) {
                MainTab.HOME -> ParentDashboardScreen(
                    parentName = parentName,
                    activeChild = sampleChildren.first(),
                    onChildClick = { onLaunchKidsMode(sampleChildren.first()) },
                    onNotificationsClick = {}
                )
                MainTab.REPORTS -> SessionOverviewScreen(onNotificationsClick = {})
                MainTab.KIDS -> ChildrenScreen(
                    children = sampleChildren,
                    onAddChildClick = {},
                    onChildClick = onLaunchKidsMode,
                    onNotificationsClick = {}
                )
                MainTab.SETTINGS -> SettingsPlaceholderScreen()
            }
        }
    }
}
