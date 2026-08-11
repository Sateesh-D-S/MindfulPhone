package com.calmsprout.app.ui.screens.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.calmsprout.app.R
import com.calmsprout.app.ui.components.CircularProgressRing
import com.calmsprout.app.ui.components.NotificationBellButton
import com.calmsprout.app.ui.theme.CalmSproutTheme
import com.calmsprout.app.ui.theme.DashboardAmber
import com.calmsprout.app.ui.theme.DashboardCream
import com.calmsprout.app.ui.theme.OnDashboardAmber
import com.calmsprout.app.ui.theme.OnDashboardCream

private const val SCREEN_TIME_PROGRESS = 0.55f
private const val SCREEN_TIME_TODAY = "1h 25m"
private const val SCREEN_TIME_LIMIT = "2h 30m"

@Composable
fun ParentDashboardScreen(
    parentName: String,
    activeChild: ChildProfile,
    onChildClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        DashboardHeader(parentName = parentName, onNotificationsClick = onNotificationsClick)
        Spacer(modifier = Modifier.height(20.dp))
        ChildSummaryCard(child = activeChild, onClick = onChildClick)
        Spacer(modifier = Modifier.height(20.dp))
        ScreenTimeCard()
        Spacer(modifier = Modifier.height(20.dp))
        BalanceCard()
    }
}

@Composable
private fun DashboardHeader(parentName: String, onNotificationsClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(id = R.string.dashboard_greeting),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = parentName,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
        NotificationBellButton(onClick = onNotificationsClick)
    }
}

@Composable
private fun ChildSummaryCard(child: ChildProfile, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = child.avatarRes),
            contentDescription = null,
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = child.name,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = stringResource(id = R.string.children_age_years, child.age),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
            )
            if (child.isActive) {
                Text(
                    text = stringResource(id = R.string.dashboard_child_status_active),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
                )
            }
        }
        Image(
            painter = painterResource(id = R.drawable.img_sprout_small),
            contentDescription = null,
            modifier = Modifier.size(56.dp)
        )
    }
}

@Composable
private fun ScreenTimeCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = DashboardCream,
        shape = RoundedCornerShape(20.dp)
    ) {
        Box {
            Image(
                painter = painterResource(id = R.drawable.img_hills_banner),
                contentDescription = null,
                contentScale = ContentScale.FillWidth,
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = stringResource(id = R.string.dashboard_screen_time_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = OnDashboardCream
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = SCREEN_TIME_TODAY,
                            style = MaterialTheme.typography.headlineMedium,
                            color = OnDashboardCream
                        )
                        Text(
                            text = stringResource(
                                id = R.string.dashboard_screen_time_of_limit,
                                SCREEN_TIME_LIMIT
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                            color = OnDashboardCream.copy(alpha = 0.75f)
                        )
                    }
                    CircularProgressRing(progress = SCREEN_TIME_PROGRESS) {
                        Text(
                            text = "${(SCREEN_TIME_PROGRESS * 100).toInt()}%",
                            style = MaterialTheme.typography.titleMedium,
                            color = OnDashboardCream
                        )
                    }
                }
                Spacer(modifier = Modifier.height(56.dp))
            }
        }
    }
}

@Composable
private fun BalanceCard() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DashboardAmber, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(id = R.string.dashboard_balance_title),
                style = MaterialTheme.typography.titleMedium,
                color = OnDashboardAmber
            )
            Text(
                text = stringResource(id = R.string.dashboard_balance_message),
                style = MaterialTheme.typography.titleMedium,
                color = OnDashboardAmber
            )
            Text(
                text = stringResource(id = R.string.dashboard_balance_encouragement),
                style = MaterialTheme.typography.bodyMedium,
                color = OnDashboardAmber.copy(alpha = 0.8f)
            )
        }
        Image(
            painter = painterResource(id = R.drawable.img_sprout_small),
            contentDescription = null,
            modifier = Modifier.size(64.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ParentDashboardScreenPreview() {
    CalmSproutTheme {
        ParentDashboardScreen(
            parentName = "Devaki",
            activeChild = sampleChildren.first(),
            onChildClick = {},
            onNotificationsClick = {}
        )
    }
}
