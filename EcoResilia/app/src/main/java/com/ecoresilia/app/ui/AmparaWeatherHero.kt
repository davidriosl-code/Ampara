package com.ecoresilia.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ecoresilia.app.R
import java.util.Locale

@Composable
fun AmparaWeatherHero(
    ciudad: String,
    codigo: Int?,
    temperatura: Double?,
    cargando: Boolean
) {
    val video = when (codigo) {
        0, 1 -> R.raw.ampara_weather_sun
        51, 53, 55, 61, 63, 65,
        80, 81, 82, 95, 96, 99 ->
            R.raw.ampara_weather_rain
        else -> R.raw.ampara_weather_partly
    }

    val temperaturaTexto = if (temperatura != null) {
        String.format(
            Locale.getDefault(),
            "%.1f °C",
            temperatura
        )
    } else {
        "-- °C"
    }

    val condicion = when (codigo) {
        0 -> "Cielo despejado"
        1, 2, 3 -> "Nubosidad variable"
        45, 48 -> "Neblina"
        51, 53, 55, 61, 63, 65,
        80, 81, 82 -> "Lluvia"
        71, 73, 75, 77, 85, 86 -> "Nieve"
        95, 96, 99 -> "Tormenta"
        null -> "Condiciones por consultar"
        else -> "Condiciones meteorológicas"
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .clip(RoundedCornerShape(28.dp))
            .border(
                1.dp,
                Color.White.copy(alpha = 0.92f),
                RoundedCornerShape(28.dp)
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
                            Color(0x22082F40),
                            Color(0x77082436),
                            Color(0xC5082436)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "AMPARA · CLIMA",
                color = Color.White.copy(alpha = 0.90f),
                style = MaterialTheme.typography.labelLarge
            )

            Text(
                text = ciudad,
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = temperaturaTexto,
                color = Color.White,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = if (cargando) {
                    "Actualizando información..."
                } else {
                    condicion
                },
                color = Color.White.copy(alpha = 0.95f),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}