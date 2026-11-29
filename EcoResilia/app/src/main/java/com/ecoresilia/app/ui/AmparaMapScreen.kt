package com.ecoresilia.app.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

@Composable
fun AmparaMapScreen(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val owner = LocalLifecycleOwner.current

    var ciudad by remember {
        mutableStateOf("Arequipa")
    }

    var centro by remember {
        mutableStateOf(GeoPoint(-16.4090, -71.5375))
    }

    var estadoGps by remember {
        mutableStateOf("Pulsa Mi ubicación para localizarte.")
    }

    var consultandoGps by remember {
        mutableStateOf(false)
    }

    val mapa = remember(context) {
        Configuration.getInstance().userAgentValue =
            "AMPARA/0.1 (${context.packageName})"

        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(12.0)
            controller.setCenter(GeoPoint(-16.4090, -71.5375))
            minZoomLevel = 4.0
            maxZoomLevel = 19.0
        }
    }

    val marcador = remember(mapa) {
        Marker(mapa).apply {
            position = GeoPoint(-16.4090, -71.5375)
            title = "Arequipa"
            setAnchor(
                Marker.ANCHOR_CENTER,
                Marker.ANCHOR_BOTTOM
            )
            mapa.overlays.add(this)
        }
    }

    DisposableEffect(owner, mapa) {
        val observador = LifecycleEventObserver { _, evento ->
            when (evento) {
                Lifecycle.Event.ON_RESUME -> mapa.onResume()
                Lifecycle.Event.ON_PAUSE -> mapa.onPause()
                else -> Unit
            }
        }

        owner.lifecycle.addObserver(observador)

        if (
            owner.lifecycle.currentState.isAtLeast(
                Lifecycle.State.RESUMED
            )
        ) {
            mapa.onResume()
        }

        onDispose {
            owner.lifecycle.removeObserver(observador)
            mapa.onPause()
            mapa.onDetach()
        }
    }

    LaunchedEffect(centro) {
        marcador.position = centro
        marcador.title = ciudad

        mapa.controller.setCenter(centro)
        mapa.controller.setZoom(
            if (ciudad == "Mi ubicación") 16.0 else 12.0
        )
        mapa.invalidate()
    }

    fun solicitarGps() {
        val precisa = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val aproximada = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (!precisa && !aproximada) {
            estadoGps = "Permiso de ubicación no concedido."
            return
        }

        consultandoGps = true
        estadoGps = "Buscando tu posición..."

        val cliente = LocationServices
            .getFusedLocationProviderClient(context)

        val prioridad = if (precisa) {
            Priority.PRIORITY_HIGH_ACCURACY
        } else {
            Priority.PRIORITY_BALANCED_POWER_ACCURACY
        }

        try {
            cliente.getCurrentLocation(
                prioridad,
                CancellationTokenSource().token
            ).addOnSuccessListener { ubicacion ->
                consultandoGps = false

                if (ubicacion == null) {
                    estadoGps = "No se obtuvo ubicación. Activa el GPS e intenta otra vez."
                } else {
                    ciudad = "Mi ubicación"

                    centro = GeoPoint(
                        ubicacion.latitude,
                        ubicacion.longitude
                    )

                    estadoGps = if (ubicacion.hasAccuracy()) {
                        "Precisión aproximada: ${ubicacion.accuracy.toInt()} m"
                    } else {
                        "Ubicación obtenida."
                    }
                }
            }.addOnFailureListener {
                consultandoGps = false
                estadoGps = "No se pudo obtener tu ubicación."
            }
        } catch (e: SecurityException) {
            consultandoGps = false
            estadoGps = "Permiso de ubicación insuficiente."
        }
    }

    val permisos = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { resultado ->
        if (resultado.values.any { it }) {
            solicitarGps()
        } else {
            estadoGps = "Puedes seguir usando el mapa sin GPS."
        }
    }

    fun irACiudad(nombre: String) {
        ciudad = nombre

        centro = if (nombre == "Lima") {
            GeoPoint(-12.0464, -77.0428)
        } else {
            GeoPoint(-16.4090, -71.5375)
        }

        estadoGps = "Explorando $nombre"
    }

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        Text(
            text = "Mapa de AMPARA",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(
                start = 16.dp,
                top = 12.dp,
                bottom = 4.dp
            )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = ciudad == "Arequipa",
                onClick = { irACiudad("Arequipa") },
                label = { Text("Arequipa") }
            )

            FilterChip(
                selected = ciudad == "Lima",
                onClick = { irACiudad("Lima") },
                label = { Text("Lima") }
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    val precisa = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.ACCESS_FINE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED

                    val aproximada = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    ) == PackageManager.PERMISSION_GRANTED

                    if (precisa || aproximada) {
                        solicitarGps()
                    } else {
                        permisos.launch(
                            arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            )
                        )
                    }
                },
                enabled = !consultandoGps
            ) {
                Text(
                    if (consultandoGps) {
                        "Localizando..."
                    } else {
                        "Mi ubicación"
                    }
                )
            }

            Spacer(Modifier.width(10.dp))

            Text(
                text = estadoGps,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.weight(1f)
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            AndroidView(
                factory = { mapa },
                modifier = Modifier.fillMaxSize()
            )

            Surface(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp),
                color = MaterialTheme.colorScheme.surface.copy(
                    alpha = 0.94f
                ),
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = "© OpenStreetMap contributors",
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(6.dp)
                )
            }
        }
    }
}