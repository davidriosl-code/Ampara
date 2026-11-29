package com.ecoresilia.app.ui
import androidx.compose.ui.graphics.Color

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ecoresilia.app.data.ClimaActual
import com.ecoresilia.app.data.AmparaIntegrationSummary
import com.ecoresilia.app.data.WeatherRepository
import kotlinx.coroutines.CancellationException
import java.util.Locale

private data class CiudadClima(
    val nombre: String,
    val latitud: Double,
    val longitud: Double
)

private val ciudades = listOf(
    CiudadClima("Arequipa", -16.4090, -71.5375),
    CiudadClima("Lima", -12.0464, -77.0428)
)
private fun describirClima(codigo: Int): String {
    return when (codigo) {
        0 -> "Cielo despejado"
        1, 2, 3 -> "Parcialmente nublado"
        45, 48 -> "Neblina"
        51, 53, 55, 61, 63, 65, 80, 81, 82 -> "Lluvia"
        71, 73, 75, 77, 85, 86 -> "Nieve"
        95, 96, 99 -> "Tormenta"
        else -> "Condición meteorológica $codigo"
    }
}

@Composable
fun WeatherHomeScreen(
    modifier: Modifier = Modifier,
    summary: AmparaIntegrationSummary,
    onMap: () -> Unit,
    onBag: () -> Unit,
    onAlerts: () -> Unit,
    onGuide: () -> Unit
) {
    val repositorio = remember { WeatherRepository() }

    var indiceCiudad by rememberSaveable {
        mutableIntStateOf(0)
    }

    val ciudad = ciudades[indiceCiudad]

    var clima by remember {
        mutableStateOf<ClimaActual?>(null)
    }

    var cargando by remember {
        mutableStateOf(false)
    }

    var error by remember {
        mutableStateOf<String?>(null)
    }

    var actualizaciones by remember {
        mutableIntStateOf(0)
    }

    LaunchedEffect(indiceCiudad, actualizaciones) {
        clima = null
        error = null
        cargando = true

        try {
            clima = repositorio.consultarClima(
                latitud = ciudad.latitud,
                longitud = ciudad.longitud
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            error = "No se pudo consultar el clima. Revisa la conexión."
        } finally {
            cargando = false
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AmparaIntegrationPanel(
            summary = summary,
            onMap = onMap,
            onBag = onBag,
            onAlerts = onAlerts,
            onGuide = onGuide
        )

        AmparaPageBanner(
            title = "Clima y prevención",
            subtitle = "Información meteorológica para prepararte"
        )

        Text(
            text = "Clima actual",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = "Selecciona una ciudad",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ciudades.forEachIndexed { indice, item ->
                FilterChip(
                    selected = indiceCiudad == indice,
                    enabled = !cargando,
                    onClick = {
                        indiceCiudad = indice
                    },
                    label = {
                        Text(item.nombre)
                    }
                )
            }
        }

        Text(
            text = "${ciudad.nombre}, Perú",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )

        AmparaWeatherHero(
            ciudad = ciudad.nombre,
            codigo = clima?.codigoMeteorologico,
            temperatura = clima?.temperaturaC,
            cargando = cargando
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.82f)
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (cargando && clima == null) {
                    CircularProgressIndicator()

                    Text(
                        text = "Consultando el clima...",
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                val dato = clima

                if (dato != null) {
                    Text(
                        text = String.format(
                            Locale.US,
                            "%.1f °C",
                            dato.temperaturaC
                        ),
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = describirClima(
                            dato.codigoMeteorologico
                        ),
                        style = MaterialTheme.typography.titleMedium
                    )

                    HorizontalDivider()

                    Text(
                        text = "Humedad: ${dato.humedadPorcentaje}%"
                    )

                    Text(
                        text = String.format(
                            Locale.US,
                            "Viento: %.1f km/h",
                            dato.vientoKmh
                        )
                    )

                    Text(
                        text = "Actualizado: ${
                            dato.horaActualizacion.replace('T', ' ')
                        }",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                val mensajeError = error

                if (mensajeError != null) {
                    Text(
                        text = mensajeError,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        Button(
            onClick = {
                actualizaciones++
            },
            enabled = !cargando,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (cargando) {
                    "Actualizando..."
                } else {
                    "Actualizar clima"
                }
            )
        }

        Text(
            text = "Información meteorológica de Open-Meteo. No sustituye los avisos oficiales.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}