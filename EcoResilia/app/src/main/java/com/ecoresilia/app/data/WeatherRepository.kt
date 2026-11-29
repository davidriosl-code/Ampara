package com.ecoresilia.app.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale

data class ClimaActual(
    val temperaturaC: Double,
    val humedadPorcentaje: Int,
    val vientoKmh: Double,
    val codigoMeteorologico: Int,
    val horaActualizacion: String
)

class WeatherRepository {

    suspend fun consultarClima(
        latitud: Double,
        longitud: Double
    ): ClimaActual = withContext(Dispatchers.IO) {

        require(latitud in -90.0..90.0) {
            "La latitud esta fuera del rango permitido."
        }

        require(longitud in -180.0..180.0) {
            "La longitud esta fuera del rango permitido."
        }

        val lat = String.format(
            Locale.US,
            "%.5f",
            latitud
        )

        val lon = String.format(
            Locale.US,
            "%.5f",
            longitud
        )

        val direccion =
            "https://api.open-meteo.com/v1/forecast" +
            "?latitude=$lat" +
            "&longitude=$lon" +
            "&current=temperature_2m,relative_humidity_2m,weather_code,wind_speed_10m" +
            "&timezone=America%2FLima"

        val conexion = (
            URL(direccion).openConnection() as HttpURLConnection
        ).apply {
            requestMethod = "GET"
            connectTimeout = 10000
            readTimeout = 10000

            setRequestProperty(
                "Accept",
                "application/json"
            )
        }

        try {

            val estado = conexion.responseCode

            if (estado !in 200..299) {
                throw IOException(
                    "Error al consultar el clima. HTTP $estado"
                )
            }

            val respuesta = conexion.inputStream
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }

            val actual = JSONObject(respuesta)
                .getJSONObject("current")

            ClimaActual(
                temperaturaC = actual.getDouble(
                    "temperature_2m"
                ),
                humedadPorcentaje = actual.getInt(
                    "relative_humidity_2m"
                ),
                vientoKmh = actual.getDouble(
                    "wind_speed_10m"
                ),
                codigoMeteorologico = actual.getInt(
                    "weather_code"
                ),
                horaActualizacion = actual.getString(
                    "time"
                )
            )

        } finally {
            conexion.disconnect()
        }
    }
}