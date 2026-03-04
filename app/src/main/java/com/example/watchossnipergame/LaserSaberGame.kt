package com.example.watchossnipergame

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.rotary.onRotaryScrollEvent
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class FlyingBlock(
    val id: Int,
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
    var nextId by remember { mutableIntStateOf(0) }


    LaunchedEffect(Unit) {
        while (true) {
            delay(450)
            // Zufällige Klötze: Winkel, Geschwindigkeit und Farbe sind jedes Mal neu.
            blocks += FlyingBlock(
                id = nextId++,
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

                // Trefferlogik: Block nah am Zentrum + Winkel ähnlich zur Schwert-Richtung.
                if (b.distance < 45f) {
                    val blockDeg = Math.toDegrees(b.angleRad.toDouble()).toFloat().normalizeDegrees()
                    val saberNorm = saberAngleDeg.normalizeDegrees()
                    val delta = shortestAngleDistance(blockDeg, saberNorm)
                    if (delta < 17f) {
                        score += 1
                    }
                    iter.remove()
                }

                if (b.distance < 0f) {
                    iter.remove()
                }
            }
        }
    }

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .onRotaryScrollEvent {
                // Lünette/Krone drehen => Schwert-Winkel ändern.
                saberAngleDeg = (saberAngleDeg + it.verticalScrollPixels * 0.35f).normalizeDegrees()
                true
            }
    ) {
        val center = this.center
        val saberLength = size.minDimension * 0.4f

        // Schwert zeichnen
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

        // Spielerpunkt im Zentrum
        drawCircle(color = Color.White, radius = 9f, center = center)

        // Anfliegende zufällige Blöcke
        blocks.forEach { block ->
            val bx = center.x + cos(block.angleRad) * block.distance
            val by = center.y + sin(block.angleRad) * block.distance
            drawCircle(
                color = block.color,
                radius = 13f,
                center = Offset(bx, by)
            )
        }

        // Score als einfache Balken-Anzeige oben (ohne Text-API, damit minimal bleibt)
        val barCount = score.coerceAtMost(20)
        repeat(barCount) { index ->
            drawCircle(
                color = Color.Green,
                radius = 2.6f,
                center = Offset(14f + index * 8f, 14f)
            )
        }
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
