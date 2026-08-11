package com.calmsprout.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private const val PIN_LENGTH = 4
private val DOT_SIZE = 14.dp
private val DOT_SPACING = 16.dp
private val DOT_BORDER_WIDTH = 1.dp

@Composable
fun PinDotsIndicator(
    filledCount: Int,
    modifier: Modifier = Modifier,
    totalCount: Int = PIN_LENGTH
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(DOT_SPACING)
    ) {
        repeat(totalCount) { index ->
            val isFilled = index < filledCount
            Box(
                modifier = Modifier
                    .size(DOT_SIZE)
                    .then(
                        if (isFilled) {
                            Modifier.background(MaterialTheme.colorScheme.primary, CircleShape)
                        } else {
                            Modifier.border(
                                width = DOT_BORDER_WIDTH,
                                color = MaterialTheme.colorScheme.outline,
                                shape = CircleShape
                            )
                        }
                    )
            )
        }
    }
}
