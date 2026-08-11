package com.calmsprout.app.ui.screens.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.calmsprout.app.R
import com.calmsprout.app.ui.components.MindfulPrimaryButton
import com.calmsprout.app.ui.components.SelectableAvatar
import com.calmsprout.app.ui.theme.CalmSproutTheme

private val avatarOptions = listOf(
    R.drawable.avatar_boy,
    R.drawable.avatar_girl,
    R.drawable.avatar_teddy_bear,
    R.drawable.avatar_bear_brown,
    R.drawable.avatar_tiger,
    R.drawable.avatar_elephant,
    R.drawable.avatar_rabbit
)

@Composable
fun ChooseAvatarScreen(
    childName: String,
    onAvatarChosen: (avatarRes: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedIndex by remember { mutableIntStateOf(-1) }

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
                text = stringResource(id = R.string.avatar_title),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(id = R.string.avatar_subtitle, childName),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(avatarOptions.size) { index ->
                    SelectableAvatar(
                        iconRes = avatarOptions[index],
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index }
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            MindfulPrimaryButton(
                text = stringResource(id = R.string.action_next),
                onClick = { onAvatarChosen(avatarOptions[selectedIndex]) },
                enabled = selectedIndex >= 0
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ChooseAvatarScreenPreview() {
    CalmSproutTheme {
        ChooseAvatarScreen(childName = "Vedha", onAvatarChosen = {})
    }
}
