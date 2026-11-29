package com.ecoresilia.app.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

/**
 * Refraccion AMPARA al tocar la pantalla.
 *
 * No consume los eventos de los botones.
 * Se desactiva en el mapa para proteger
 * desplazamiento y gestos de zoom.
 *
 * El shader original solo se utiliza en
 * dispositivos Android compatibles.
 */
@Composable
internal fun AmparaTouchSurface(
    enabled: Boolean,
    content: @Composable () -> Unit
) {
    var touch by remember {
        mutableStateOf(Offset.Unspecified)
    }

    var pressed by remember {
        mutableStateOf(false)
    }

    val opacity by animateFloatAsState(
        targetValue = if (pressed && enabled) 1f else 0f,
        animationSpec = tween(durationMillis = 170),
        label = "ampara-touch-opacity"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(enabled) {
                if (enabled) {
                    awaitEachGesture {
                        val down = awaitFirstDown(
                            requireUnconsumed = false
                        )

                        touch = down.position
                        pressed = true

                        do {
                            val event = awaitPointerEvent()

                            val active = event.changes
                                .firstOrNull { it.pressed }

                            if (active != null) {
                                touch = active.position
                            }
                        } while (active != null)

                        pressed = false
                    }
                }
            }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .amparaTouchRefraction(
                    touch = touch,
                    opacity = opacity,
                    enabled = enabled
                )
        ) {
            content()
        }

        Canvas(Modifier.fillMaxSize()) {
            if (
                enabled &&
                opacity > 0.01f &&
                !touch.x.isNaN() &&
                !touch.y.isNaN()
            ) {
                val radius = 48.dp.toPx()

                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(
                                alpha = 0.09f * opacity
                            ),
                            Color(0xFFFFE5C6).copy(
                                alpha = 0.10f * opacity
                            ),
                            Color.Transparent
                        ),
                        center = touch,
                        radius = radius
                    ),
                    center = touch,
                    radius = radius
                )

                drawCircle(
                    color = Color.White.copy(
                        alpha = 0.28f * opacity
                    ),
                    center = touch,
                    radius = radius,
                    style = Stroke(
                        width = 1.2.dp.toPx()
                    )
                )
            }
        }
    }
}