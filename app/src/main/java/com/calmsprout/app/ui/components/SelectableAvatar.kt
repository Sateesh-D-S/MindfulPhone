package com.calmsprout.app.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

private val AVATAR_SIZE = 84.dp
private val SELECTED_BORDER_WIDTH = 3.dp
private val CORNER_RADIUS = 20.dp

@Composable
fun SelectableAvatar(
    iconRes: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(CORNER_RADIUS)
    Image(
        painter = painterResource(id = iconRes),
        contentDescription = null,
        modifier = modifier
            .size(AVATAR_SIZE)
            .clip(shape)
            .clickable(onClick = onClick)
            .then(
                if (selected) {
                    Modifier.border(
                        width = SELECTED_BORDER_WIDTH,
                        color = MaterialTheme.colorScheme.primary,
                        shape = shape
                    )
                } else {
                    Modifier
                }
            )
    )
}
