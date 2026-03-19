package com.focusflow.app.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.focusflow.app.domain.model.SessionType

/**
 * Circular progress timer display with animated progress ring
 */
@Composable
fun TimerDisplay(
    remainingSeconds: Int,
    totalSeconds: Int,
    sessionType: SessionType,
    modifier: Modifier = Modifier,
    size: Dp = 280.dp,
    strokeWidth: Dp = 12.dp
) {
    val progress = if (totalSeconds > 0) {
        remainingSeconds.toFloat() / totalSeconds.toFloat()
    } else {
        0f
    }

    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(
            durationMillis = 300,
            easing = FastOutSlowInEasing
        ),
        label = "timer_progress"
    )

    val progressColor = when (sessionType) {
        SessionType.FOCUS -> MaterialTheme.colorScheme.primary
        SessionType.SHORT_BREAK -> MaterialTheme.colorScheme.secondary
        SessionType.LONG_BREAK -> MaterialTheme.colorScheme.tertiary
    }

    val backgroundColor = MaterialTheme.colorScheme.surfaceVariant

    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    val timeText = String.format("%02d:%02d", minutes, seconds)

    Box(
        modifier = modifier
            .size(size)
            .semantics {
                contentDescription = "$timeText remaining in ${sessionType.label}"
                liveRegion = androidx.compose.ui.semantics.LiveRegionMode.Polite
            }
            .drawBehind {
                // Background circle
                drawCircle(
                    color = backgroundColor,
                    radius = size.toPx() / 2 - strokeWidth.toPx() / 2,
                    style = Stroke(width = strokeWidth.toPx())
                )

                // Progress arc
                val sweepAngle = 360f * animatedProgress
                drawArc(
                    color = progressColor,
                    startAngle = -90f,
                    sweepAngle = sweepAngle,
                    useCenter = false,
                    style = Stroke(
                        width = strokeWidth.toPx(),
                        cap = StrokeCap.Round
                    ),
                    size = Size(size.toPx(), size.toPx()),
                    topLeft = Offset(0f, 0f)
                )
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = timeText,
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}
