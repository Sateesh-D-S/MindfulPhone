package com.calmsprout.app.ui.screens.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.calmsprout.app.R
import com.calmsprout.app.ui.components.MindfulPrimaryButton
import com.calmsprout.app.ui.components.PermissionCard
import com.calmsprout.app.ui.theme.CalmSproutTheme

@Composable
fun AlmostDoneScreen(
    onGrantPermissions: () -> Unit,
    modifier: Modifier = Modifier
) {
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
                text = stringResource(id = R.string.almost_done_title),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(id = R.string.almost_done_subtitle),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                PermissionCard(
                    iconRes = R.drawable.ic_permission_admin,
                    title = stringResource(id = R.string.permission_admin_title),
                    description = stringResource(id = R.string.permission_admin_desc)
                )
                PermissionCard(
                    iconRes = R.drawable.ic_permission_accessibility,
                    title = stringResource(id = R.string.permission_accessibility_title),
                    description = stringResource(id = R.string.permission_accessibility_desc)
                )
                PermissionCard(
                    iconRes = R.drawable.ic_permission_usage,
                    title = stringResource(id = R.string.permission_usage_title),
                    description = stringResource(id = R.string.permission_usage_desc)
                )
                PermissionCard(
                    iconRes = R.drawable.ic_permission_camera,
                    title = stringResource(id = R.string.permission_camera_title),
                    description = stringResource(id = R.string.permission_camera_desc)
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            MindfulPrimaryButton(
                text = stringResource(id = R.string.action_grant_permissions),
                onClick = onGrantPermissions
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AlmostDoneScreenPreview() {
    CalmSproutTheme {
        AlmostDoneScreen(onGrantPermissions = {})
    }
}
