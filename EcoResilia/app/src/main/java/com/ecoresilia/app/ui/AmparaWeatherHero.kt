package com.ecoresilia.app.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ecoresilia.app.R
import java.util.Locale

/**
 * Tarjeta climatica:
 * video ilustrativo + orbe Liquid Glass.
 *
 * El video se elige exclusivamente segun
 * el codigo meteorologico recibido.
 */
@Composable
fun AmparaWeatherHero(
    ciudad: String,
    codigo: Int?,
    temperatura: Double?,
    cargando: Boolean
) {
    val scene = AmparaWeatherScene.fromWmo(codigo)

    val video = when (scene) {
        AmparaSkyScene.SUNNY ->
            R.raw.ampara_weather_sun

        AmparaSkyScene.RAIN ->
            R.raw.ampara_weather_rain

        else ->
            R.raw.ampara_weather_partly
    }

    val symbol = when (scene) {
        AmparaSkyScene.SUNNY -> "☀"
        AmparaSkyScene.PARTLY_CLOUDY -> "☁"
        AmparaSkyScene.RAIN -> "☂"
        AmparaSkyScene.SNOW -> "❄"
        AmparaSkyScene.UNKNOWN -> "·"
    }

    val temperatureText = if (temperatura != null) {
        String.format(
            Locale.getDefault(),
            "%.1f °C",
            temperatura
        )
    } else {
        "-- °C"
    }

    val orbScale by animateFloatAsState(
        targetValue = if (cargando) 0.94f else 1f,
        animationSpec = tween(durationMillis = 300),
        label = "ampara-weather-orb"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(238.dp)
            .clip(RoundedCornerShape(29.dp))
            .border(
                1.dp,
                Color.White.copy(alpha = 0.92f),
                RoundedCornerShape(29.dp)
            )
    ) {
        WeatherVideoBackdrop(
            videoRes = video,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0x25082942),
                            Color(0x6507293C),
                            Color(0xD5082436)
                        )
                    )
                )
        )

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(
                    top = 18.dp,
                    end = 18.dp
                )
                .size(112.dp)
                .graphicsLayer {
                    scaleX = orbScale
                    scaleY = orbScale
                }
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xCAFFFFFF),
                            Color(0xA5E6F6FF),
                            Color(0xB4FFD9AC)
                        )
                    ),
                    CircleShape
                )
                .border(
                    1.5.dp,
                    Color.White.copy(alpha = 0.97f),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = symbol,
                color = Color(0xFFB9660C),
                style = MaterialTheme.typography.displayLarge
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(21.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = "AMPARA · CLIMA",
                color = Color.White.copy(alpha = 0.95f),
                style = MaterialTheme.typography.labelLarge
            )

            Text(
                text = ciudad,
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = temperatureText,
                color = Color.White,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = if (cargando) {
                    "Actualizando información..."
                } else {
                    AmparaWeatherScene.description(scene)
                },
                color = Color.White.copy(alpha = 0.96f),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}