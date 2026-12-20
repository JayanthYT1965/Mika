package com.wangzan101.mika.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class NoraMascotMood { IDLE, LISTEN, THINK, CELEBRATE }

@Composable
fun NoraOwlMascot(
    mood: NoraMascotMood = NoraMascotMood.IDLE,
    modifier: Modifier = Modifier,
    size: Dp = 128.dp,
    onClick: () -> Unit = {}
) {
    val infinite = rememberInfiniteTransition(label = "nora_owl")

    val bob by infinite.animateFloat(
        initialValue = 0f,
        targetValue = when (mood) {
            NoraMascotMood.IDLE -> -6f
            NoraMascotMood.LISTEN -> -3f
            NoraMascotMood.THINK -> -5f
            NoraMascotMood.CELEBRATE -> -18f
        },
        animationSpec = infiniteRepeatable(
            animation = tween(if (mood == NoraMascotMood.CELEBRATE) 420 else 1700, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bob"
    )

    val tilt by infinite.animateFloat(
        initialValue = if (mood == NoraMascotMood.THINK) -6f else 0f,
        targetValue = if (mood == NoraMascotMood.THINK) 5f else 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "tilt"
    )

    val wingFlap by infinite.animateFloat(
        initialValue = 0f,
        targetValue = if (mood == NoraMascotMood.CELEBRATE) 24f else 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(if (mood == NoraMascotMood.CELEBRATE) 250 else 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wing"
    )

    val pulse by infinite.animateFloat(
        initialValue = 0.76f,
        targetValue = 1.28f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse"
    )

    val interaction = remember { MutableInteractionSource() }
    val marigold = Color(0xFFFFB703)
    val coral = Color(0xFFFF7F6B)
    val mint = Color(0xFF4ECDC4)
    val sage = Color(0xFF52B788)
    val espresso = Color(0xFF2D2621)

    Box(
        modifier = modifier
            .size(size)
            .clickable(interactionSource = interaction, indication = null, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val w = this.size.width
            val h = this.size.height
            val cx = w / 2f
            val cy = h / 2f + h * 0.04f

            if (mood == NoraMascotMood.LISTEN) {
                val a = (1.3f - pulse).coerceIn(0f, 0.7f)
                drawCircle(marigold.copy(alpha = a), w * 0.34f * pulse, Offset(cx, cy), style = Stroke(5f))
                drawCircle(coral.copy(alpha = a * 0.65f), w * 0.28f * pulse, Offset(cx, cy), style = Stroke(3.5f))
            }

            drawOval(
                color = Color(0xFFE6CCB2).copy(alpha = 0.5f),
                topLeft = Offset(cx - w * 0.23f, h * 0.87f),
                size = Size(w * 0.46f, h * 0.07f)
            )

            translate(top = bob) {
                rotate(degrees = tilt, pivot = Offset(cx, cy + h * 0.2f)) {
                    drawOval(coral, Offset(cx - w * 0.16f, cy + h * 0.30f), Size(w * 0.13f, h * 0.07f))
                    drawOval(coral, Offset(cx + w * 0.03f, cy + h * 0.30f), Size(w * 0.13f, h * 0.07f))

                    rotate(-wingFlap, pivot = Offset(cx - w * 0.24f, cy + h * 0.02f)) {
                        drawRoundRect(Color(0xFFEB9300), Offset(cx - w * 0.36f, cy - h * 0.02f), Size(w * 0.18f, h * 0.27f), CornerRadius(w * 0.12f, w * 0.12f))
                    }
                    rotate(wingFlap, pivot = Offset(cx + w * 0.24f, cy + h * 0.02f)) {
                        drawRoundRect(Color(0xFFEB9300), Offset(cx + w * 0.18f, cy - h * 0.02f), Size(w * 0.18f, h * 0.27f), CornerRadius(w * 0.12f, w * 0.12f))
                    }

                    val lt = Path().apply { moveTo(cx - w * 0.21f, cy - h * 0.20f); lineTo(cx - w * 0.24f, cy - h * 0.36f); lineTo(cx - w * 0.09f, cy - h * 0.28f); close() }
                    val rt = Path().apply { moveTo(cx + w * 0.21f, cy - h * 0.20f); lineTo(cx + w * 0.24f, cy - h * 0.36f); lineTo(cx + w * 0.09f, cy - h * 0.28f); close() }
                    drawPath(lt, marigold); drawPath(rt, marigold)

                    drawOval(
                        brush = Brush.verticalGradient(listOf(Color(0xFFFFE07A), marigold), cy - h * 0.34f, cy + h * 0.34f),
                        topLeft = Offset(cx - w * 0.29f, cy - h * 0.33f),
                        size = Size(w * 0.58f, h * 0.67f)
                    )
                    drawOval(sage, Offset(cx - w * 0.08f, cy - h * 0.40f), Size(w * 0.08f, h * 0.06f))
                    drawOval(mint, Offset(cx, cy - h * 0.41f), Size(w * 0.08f, h * 0.06f))
                    drawOval(Color(0xFFFFFDF7), Offset(cx - w * 0.20f, cy + h * 0.02f), Size(w * 0.40f, h * 0.28f))
                    drawCircle(Color(0xFFFFFDF7), w * 0.12f, Offset(cx - w * 0.11f, cy - h * 0.11f))
                    drawCircle(Color(0xFFFFFDF7), w * 0.12f, Offset(cx + w * 0.11f, cy - h * 0.11f))

                    if (mood == NoraMascotMood.CELEBRATE) {
                        val s = Stroke(width = w * 0.025f, cap = StrokeCap.Round)
                        val le = Path().apply { moveTo(cx - w * 0.16f, cy - h * 0.10f); quadraticTo(cx - w * 0.11f, cy - h * 0.17f, cx - w * 0.06f, cy - h * 0.10f) }
                        val re = Path().apply { moveTo(cx + w * 0.06f, cy - h * 0.10f); quadraticTo(cx + w * 0.11f, cy - h * 0.17f, cx + w * 0.16f, cy - h * 0.10f) }
                        drawPath(le, espresso, style = s); drawPath(re, espresso, style = s)
                    } else {
                        val po = if (mood == NoraMascotMood.THINK) Offset(w * 0.02f, -h * 0.025f) else Offset.Zero
                        val pr = if (mood == NoraMascotMood.LISTEN) w * 0.060f else w * 0.052f
                        drawCircle(espresso, pr, Offset(cx - w * 0.11f, cy - h * 0.11f) + po)
                        drawCircle(espresso, pr, Offset(cx + w * 0.11f, cy - h * 0.11f) + po)
                        drawCircle(Color.White, w * 0.018f, Offset(cx - w * 0.13f, cy - h * 0.13f) + po)
                        drawCircle(Color.White, w * 0.018f, Offset(cx + w * 0.09f, cy - h * 0.13f) + po)
                    }

                    drawOval(Color(0xFFFF9E8A).copy(alpha = 0.65f), Offset(cx - w * 0.25f, cy - h * 0.04f), Size(w * 0.08f, h * 0.045f))
                    drawOval(Color(0xFFFF9E8A).copy(alpha = 0.65f), Offset(cx + w * 0.17f, cy - h * 0.04f), Size(w * 0.08f, h * 0.045f))
                    val beak = Path().apply {
                        moveTo(cx - w * 0.045f, cy - h * 0.055f)
                        quadraticTo(cx, cy - h * 0.08f, cx + w * 0.045f, cy - h * 0.055f)
                        lineTo(cx, cy + h * 0.01f); close()
                    }
                    drawPath(beak, coral)
                }
            }
        }
    }
}
