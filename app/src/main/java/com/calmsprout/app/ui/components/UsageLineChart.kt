package com.calmsprout.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

private val CHART_HEIGHT = 180.dp
private val LINE_STROKE_WIDTH = 3.dp
private val POINT_RADIUS = 4.dp
private val LABEL_SPACING = 8.dp

@Composable
fun UsageLineChart(
    values: List<Float>,
    labels: List<String>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        val lineColor = MaterialTheme.colorScheme.primary
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(CHART_HEIGHT)
        ) {
            if (values.size < 2) return@Canvas

            val stepX = size.width / (values.size - 1)
            val points = values.mapIndexed { index, value ->
                Offset(
                    x = index * stepX,
                    y = size.height * (1f - value.coerceIn(0f, 1f))
                )
            }

            val linePath = Path().apply {
                moveTo(points.first().x, points.first().y)
                for (point in points.drop(1)) {
                    lineTo(point.x, point.y)
                }
            }
            val fillPath = Path().apply {
                addPath(linePath)
                lineTo(points.last().x, size.height)
                lineTo(points.first().x, size.height)
                close()
            }

            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(
                    colors = listOf(lineColor.copy(alpha = 0.35f), Color.Transparent)
                )
            )
            drawPath(
                path = linePath,
                color = lineColor,
                style = Stroke(width = LINE_STROKE_WIDTH.toPx(), cap = StrokeCap.Round)
            )
            points.forEach { point ->
                drawCircle(color = lineColor, radius = POINT_RADIUS.toPx(), center = point)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = LABEL_SPACING)
        ) {
            labels.forEach { label ->
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
