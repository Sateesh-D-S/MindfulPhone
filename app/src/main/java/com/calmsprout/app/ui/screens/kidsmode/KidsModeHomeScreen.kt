package com.calmsprout.app.ui.screens.kidsmode

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.calmsprout.app.R
import com.calmsprout.app.ui.components.KidsAppCard
import com.calmsprout.app.ui.theme.CalmSproutTheme

private data class KidsApp(val labelRes: Int, val color: Color)

private val kidsApps = listOf(
    KidsApp(R.string.kids_home_app_youtube, Color(0xFFE53935)),
    KidsApp(R.string.kids_home_app_drawing, Color(0xFF8E24AA)),
    KidsApp(R.string.kids_home_app_tictactoe, Color(0xFF1E88E5)),
    KidsApp(R.string.kids_home_app_food, Color(0xFFFDD835)),
    KidsApp(R.string.kids_home_app_audio, Color(0xFF00ACC1)),
    KidsApp(R.string.kids_home_app_alphabets, Color(0xFF43A047))
)

private val skyGradient = Brush.verticalGradient(
    colors = listOf(Color(0xFFAEE1F9), Color(0xFFEFF8EE))
)

private const val PILL_SHAPE_PERCENT = 50

@Composable
fun KidsModeHomeScreen(
    childName: String,
    onParentAreaClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(skyGradient)
            .padding(24.dp)
    ) {
        Text(
            text = stringResource(id = R.string.kids_home_greeting, childName),
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = stringResource(id = R.string.kids_home_subtitle),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(kidsApps.size) { index ->
                val app = kidsApps[index]
                KidsAppCard(
                    label = stringResource(id = app.labelRes),
                    iconColor = app.color,
                    onClick = {}
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        ParentAreaButton(onClick = onParentAreaClick)
    }
}

@Composable
private fun ParentAreaButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(PILL_SHAPE_PERCENT))
            .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f))
            .clickable(onClick = onClick)
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "🔒", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(id = R.string.kids_home_parent_area),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun KidsModeHomeScreenPreview() {
    CalmSproutTheme {
        KidsModeHomeScreen(childName = "Vedha", onParentAreaClick = {})
    }
}
