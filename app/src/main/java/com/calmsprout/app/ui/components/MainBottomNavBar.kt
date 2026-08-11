package com.calmsprout.app.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
private val BAR_CORNER_RADIUS = 28.dp
private val BAR_VERTICAL_PADDING = 12.dp
private val BAR_HORIZONTAL_PADDING = 24.dp
private val ICON_BUTTON_SIZE = 48.dp
private val ICON_SIZE = 26.dp

@Composable
fun MainBottomNavBar(
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(
            topStart = BAR_CORNER_RADIUS,
            topEnd = BAR_CORNER_RADIUS
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = BAR_HORIZONTAL_PADDING, vertical = BAR_VERTICAL_PADDING),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            MainTab.entries.forEach { tab ->
                NavIconButton(
                    tab = tab,
                    selected = tab == selectedTab,
                    onClick = { onTabSelected(tab) }
                )
            }
        }
    }
}

@Composable
private fun NavIconButton(tab: MainTab, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(ICON_BUTTON_SIZE)
            .clickable(onClick = onClick)
            .then(
                if (selected) {
                    Modifier.background(MaterialTheme.colorScheme.primaryContainer, CircleShape)
                } else {
                    Modifier
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = tab.iconRes),
            contentDescription = null,
            modifier = Modifier.size(ICON_SIZE)
        )
    }
}
