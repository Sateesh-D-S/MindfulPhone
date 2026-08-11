package com.calmsprout.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val APP_ICON_SIZE = 44.dp
private val APP_ICON_CORNER_RADIUS = 12.dp
private val TOGGLE_SIZE = 28.dp
private val TOGGLE_BORDER_WIDTH = 2.dp
private val ROW_VERTICAL_PADDING = 14.dp
private val ROW_SPACING = 16.dp

@Composable
fun AppToggleRow(
    label: String,
    iconColor: Color,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = ROW_VERTICAL_PADDING),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(APP_ICON_SIZE)
                .background(iconColor, RoundedCornerShape(APP_ICON_CORNER_RADIUS)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label.take(1),
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )
        }

        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = ROW_SPACING)
        )

        ToggleIndicator(checked = checked)
    }
}

@Composable
private fun ToggleIndicator(checked: Boolean) {
    Box(
        modifier = Modifier
            .size(TOGGLE_SIZE)
            .then(
                if (checked) {
                    Modifier.background(MaterialTheme.colorScheme.primary, CircleShape)
                } else {
                    Modifier.border(TOGGLE_BORDER_WIDTH, MaterialTheme.colorScheme.outline, CircleShape)
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        if (checked) {
            Text(
                text = "✓",
                style = MaterialTheme.typography.labelMedium,
                color = Color.White
            )
        }
    }
}
