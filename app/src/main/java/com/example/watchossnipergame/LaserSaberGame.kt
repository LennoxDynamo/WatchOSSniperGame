package com.example.watchossnipergame

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.focusable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.rotary.onRotaryScrollEvent
import androidx.wear.compose.material.Text
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class FlyingBlock(
    var angleRad: Float,
    var distance: Float,
    val speed: Float,
    val color: Color
)

@Composable
fun LaserSaberGame(modifier: Modifier = Modifier) {
    val blocks = remember { mutableStateListOf<FlyingBlock>() }
    var saberAngleDeg by remember { mutableFloatStateOf(0f) }
    var score by remember { mutableIntStateOf(0) }
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(450)
            blocks += FlyingBlock(
                angleRad = Random.nextFloat() * (2f * PI.toFloat()),
                distance = 260f,
                speed = Random.nextFloat() * 2.3f + 1.2f,
                color = listOf(Color.Cyan, Color.Magenta, Color.Yellow, Color.Green).random()
            )
        }
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(16)
            val iter = blocks.iterator()
            while (iter.hasNext()) {
                val b = iter.next()
                b.distance -= b.speed

                if (b.distance < 45f) {
                    val blockDeg = Math.toDegrees(b.angleRad.toDouble()).toFloat().normalizeDegrees()
                    val saberNorm = saberAngleDeg.normalizeDegrees()
                    val delta = shortestAngleDistance(blockDeg, saberNorm)
                    if (delta < 17f) score += 1
                    iter.remove()
                } else if (b.distance < 0f) {
                    iter.remove()
                }
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .focusRequester(focusRequester)
            .focusable()
            .onRotaryScrollEvent {
                saberAngleDeg = (saberAngleDeg + it.verticalScrollPixels * 0.35f).normalizeDegrees()
                true
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = this.center
            val saberLength = size.minDimension * 0.4f

            val saberRad = Math.toRadians(saberAngleDeg.toDouble())
            val saberEnd = Offset(
                x = center.x + (cos(saberRad) * saberLength).toFloat(),
                y = center.y + (sin(saberRad) * saberLength).toFloat()
            )
            drawLine(
                color = Color.Red,
                start = center,
                end = saberEnd,
                strokeWidth = 10f
            )

            drawCircle(color = Color.White, radius = 9f, center = center)

            blocks.forEach { block ->
                val bx = center.x + cos(block.angleRad) * block.distance
                val by = center.y + sin(block.angleRad) * block.distance
                drawCircle(
                    color = block.color,
                    radius = 13f,
                    center = Offset(bx, by)
                )
            }
        }

        Text(
            text = "Score: $score",
            color = Color.White,
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
}

private fun Float.normalizeDegrees(): Float {
    var d = this % 360f
    if (d < 0f) d += 360f
    return d
}

private fun shortestAngleDistance(a: Float, b: Float): Float {
    val diff = kotlin.math.abs(a - b) % 360f
    return if (diff > 180f) 360f - diff else diff
}

@Suppress("unused")
private fun angleBetween(center: Offset, target: Offset): Float {
    val dy = target.y - center.y
    val dx = target.x - center.x
    return Math.toDegrees(atan2(dy, dx).toDouble()).toFloat().normalizeDegrees()
}
