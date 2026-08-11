package com.calmsprout.app.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.calmsprout.app.R
import com.calmsprout.app.ui.components.NotificationBellButton
import com.calmsprout.app.ui.components.TopAppRow
import com.calmsprout.app.ui.components.UsageLineChart
import com.calmsprout.app.ui.theme.CalmSproutTheme

private const val SCREEN_TIME_TOTAL = "1h 25m"
private const val SCREEN_TIME_LIMIT = "2h 30m"
private const val PILL_SHAPE_PERCENT = 50
private val usageByHour = listOf(0.2f, 0.5f, 0.15f, 0.35f, 0.2f, 0.55f, 0.4f, 0.9f)
private val usageLabels = listOf("6AM", "12PM", "6PM", "12AM")

private data class TopApp(val name: String, val color: Color, val duration: String)

private val topApps = listOf(
    TopApp("YouTube Kids", Color(0xFFE53935), "45m"),
    TopApp("Learn Alphabets", Color(0xFF43A047), "35m"),
    TopApp("Food Game", Color(0xFFFDD835), "25m")
)

@Composable
fun SessionOverviewScreen(
    onNotificationsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        SessionOverviewHeader(onNotificationsClick = onNotificationsClick)
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = SCREEN_TIME_TOTAL,
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = stringResource(id = R.string.session_overview_total_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = stringResource(id = R.string.session_overview_of_limit, SCREEN_TIME_LIMIT),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )
        Spacer(modifier = Modifier.height(24.dp))
        UsageLineChart(values = usageByHour, labels = usageLabels)
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = stringResource(id = R.string.session_overview_top_apps),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        topApps.forEach { app ->
            TopAppRow(label = app.name, iconColor = app.color, duration = app.duration)
        }
    }
}

@Composable
private fun SessionOverviewHeader(onNotificationsClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(PILL_SHAPE_PERCENT))
                .padding(horizontal = 20.dp, vertical = 10.dp)
        ) {
            Text(
                text = "${stringResource(id = R.string.session_overview_period_today)}  ⌄",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant, CircleShape)
            )
            Spacer(modifier = Modifier.width(12.dp))
            NotificationBellButton(onClick = onNotificationsClick)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SessionOverviewScreenPreview() {
    CalmSproutTheme {
        SessionOverviewScreen(onNotificationsClick = {})
    }
}
