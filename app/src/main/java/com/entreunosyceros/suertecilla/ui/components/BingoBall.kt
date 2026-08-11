package com.entreunosyceros.suertecilla.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.entreunosyceros.suertecilla.ui.theme.BingoRed
import com.entreunosyceros.suertecilla.ui.theme.Cream
import com.entreunosyceros.suertecilla.ui.theme.Gold
import kotlin.math.min

@Composable
fun BingoBall(
    number: Int?,
    isShaking: Boolean,
    reveal: Boolean,
    modifier: Modifier = Modifier,
    size: Dp = 220.dp
) {
    val scale = remember { Animatable(0.85f) }
    val rotation = remember { Animatable(0f) }
    val bounce = remember { Animatable(0f) }

    val infinite = rememberInfiniteTransition(label = "shakeBall")
    val shakeTilt by infinite.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(70),
            repeatMode = RepeatMode.Reverse
        ),
        label = "tilt"
    )
    val shakeScale by infinite.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(90),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    LaunchedEffect(reveal, number) {
        if (reveal && number != null) {
            scale.snapTo(0.2f)
            rotation.snapTo(-28f)
            bounce.snapTo(-80f)
            scale.animateTo(1.15f, spring(dampingRatio = 0.45f, stiffness = 280f))
            rotation.animateTo(0f, spring(dampingRatio = 0.5f, stiffness = 220f))
            bounce.animateTo(0f, spring(dampingRatio = 0.55f, stiffness = 260f))
            scale.animateTo(1f, tween(180, easing = FastOutSlowInEasing))
        }
    }

    LaunchedEffect(isShaking) {
        if (!isShaking && !reveal) {
            scale.animateTo(1f, tween(200))
            rotation.snapTo(0f)
            bounce.snapTo(0f)
        }
    }

    val displayScale = if (isShaking) shakeScale else scale.value
    val displayRotation = if (isShaking) shakeTilt else rotation.value

    Box(
        modifier = modifier
            .size(size)
            .graphicsLayer {
                scaleX = displayScale
                scaleY = displayScale
                rotationZ = displayRotation
                translationY = bounce.value
            },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val radius = min(this.size.width, this.size.height) / 2f
            val center = Offset(this.size.width / 2f, this.size.height / 2f)

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFFE57373), BingoRed, Color(0xFF8E0000)),
                    center = center.copy(x = center.x - radius * 0.25f, y = center.y - radius * 0.3f),
                    radius = radius * 1.2f
                ),
                radius = radius,
                center = center
            )

            drawCircle(
                color = Cream,
                radius = radius * 0.62f,
                center = center
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color.White.copy(alpha = 0.55f), Color.Transparent),
                    center = Offset(center.x - radius * 0.28f, center.y - radius * 0.32f),
                    radius = radius * 0.55f
                ),
                radius = radius * 0.55f,
                center = Offset(center.x - radius * 0.18f, center.y - radius * 0.22f)
            )

            // Subtle rim accent
            drawCircle(
                color = Gold.copy(alpha = 0.35f),
                radius = radius * 0.98f,
                center = center,
                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 4f)
            )
        }

        Text(
            text = number?.toString() ?: "?",
            color = BingoRed,
            fontSize = if ((number ?: 0) >= 100) 52.sp else 64.sp,
            fontWeight = FontWeight.Black,
            style = MaterialTheme.typography.displayLarge.copy(
                shadow = Shadow(
                    color = Color.Black.copy(alpha = 0.15f),
                    offset = Offset(2f, 3f),
                    blurRadius = 4f
                )
            )
        )
    }
}
