package com.calmsprout.app.ui.screens.onboarding

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.calmsprout.app.R
import com.calmsprout.app.ui.components.AppToggleRow
import com.calmsprout.app.ui.components.MindfulPrimaryButton
import com.calmsprout.app.ui.theme.CalmSproutTheme

private data class AllowedApp(val name: String, val color: Color, val initiallyAllowed: Boolean)

private val allowedAppOptions = listOf(
    AllowedApp("YouTube Kids", Color(0xFFE53935), initiallyAllowed = true),
    AllowedApp("Boat & Train", Color(0xFFFB8C00), initiallyAllowed = true),
    AllowedApp("Tic Tac Toe", Color(0xFF1E88E5), initiallyAllowed = true),
    AllowedApp("Drawing Game", Color(0xFF8E24AA), initiallyAllowed = false),
    AllowedApp("Learn Alphabets", Color(0xFF43A047), initiallyAllowed = true),
    AllowedApp("Food Game", Color(0xFFFDD835), initiallyAllowed = true),
    AllowedApp("Audio player", Color(0xFF00ACC1), initiallyAllowed = false)
)

@Composable
fun SelectAllowedAppsScreen(
    childName: String,
    onNext: (allowedAppNames: List<String>) -> Unit,
    modifier: Modifier = Modifier
) {
    val checkedStates = remember {
        allowedAppOptions.map { it.initiallyAllowed }.toMutableStateList()
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
                .padding(top = 64.dp, bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(id = R.string.allowed_apps_title),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(id = R.string.allowed_apps_subtitle, childName),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(allowedAppOptions.size) { index ->
                    val app = allowedAppOptions[index]
                    AppToggleRow(
                        label = app.name,
                        iconColor = app.color,
                        checked = checkedStates[index],
                        onCheckedChange = { checkedStates[index] = it }
                    )
                    if (index < allowedAppOptions.lastIndex) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            MindfulPrimaryButton(
                text = stringResource(id = R.string.action_next),
                onClick = {
                    val allowedNames = allowedAppOptions.filterIndexed { index, _ ->
                        checkedStates[index]
                    }.map { it.name }
                    onNext(allowedNames)
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SelectAllowedAppsScreenPreview() {
    CalmSproutTheme {
        SelectAllowedAppsScreen(childName = "Vedha", onNext = {})
    }
}
