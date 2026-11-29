package com.ecoresilia.app.ui
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.FirebaseMessaging
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ecoresilia.app.data.EmergencyNotice
import com.ecoresilia.app.data.EmergencyNoticeCatalog
import com.ecoresilia.app.data.EmergencyNoticeCategory
import com.ecoresilia.app.data.EmergencyNoticeFilter
import com.ecoresilia.app.data.EmergencyNoticeSamples
import com.ecoresilia.app.data.CitizenReportStore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun EmergencyAlertsScreen(
    modifier: Modifier = Modifier,
    notices: List<EmergencyNotice> = emptyList(),
    reportStore: CitizenReportStore
) {
    var search by rememberSaveable {
        mutableStateOf("")
    }

    var demoMode by rememberSaveable {
        mutableStateOf(false)
    }

    var verifiedOnly by rememberSaveable {
        mutableStateOf(false)
    }

    var category by remember {
        mutableStateOf<EmergencyNoticeCategory?>(null)
    }

    var selectedNotice by remember {
        mutableStateOf<EmergencyNotice?>(null)
    }

    val source = if (demoMode) {
        EmergencyNoticeSamples.examples
    } else {
        notices
    }

    val filtered = EmergencyNoticeFilter.apply(
        notices = source,
        query = search,
        category = category,
        verifiedOnly = verifiedOnly
    )

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                AmparaPageBanner(
                    title = "Avisos y comunidad",
                    subtitle = "Información, prevención y reportes"
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "Avisos de emergencia",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Explora avisos, busca informacion y filtra por tipo de emergencia.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                ElevatedCard(
    colors = CardDefaults.elevatedCardColors(
        containerColor = Color.White.copy(alpha = 0.84f)
    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Estado del servicio",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )

                        Text(
                            text = "La conexion con fuentes oficiales en tiempo real aun no esta habilitada.",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        HorizontalDivider()

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "Modo demostracion",
                                    style = MaterialTheme.typography.titleSmall
                                )

                                Text(
                                    text = "Usar ejemplos ficticios para probar la pantalla.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Switch(
                                checked = demoMode,
                                onCheckedChange = {
                                    demoMode = it
                                    selectedNotice = null
                                }
                            )
                        }

                        if (demoMode) {
                            Text(
                                text = "SIMULACION: Los avisos mostrados son ejemplos. No corresponden a emergencias reales.",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }

            item {
                FirebasePushControl()
            }

            item {
                CitizenReportsSection(store = reportStore)
            }

            item {
                Text(
                    text = "Buscar avisos",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    label = { Text("Buscar") },
                    placeholder = {
                        Text("Sismo, lluvia, huaico...")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Text(
                    text = "Filtrar por emergencia",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = category == null,
                        onClick = { category = null },
                        label = { Text("Todos") }
                    )

                    EmergencyNoticeCatalog.categories.forEach { current ->
                        FilterChip(
                            selected = category == current,
                            onClick = { category = current },
                            label = { Text(current.label) }
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Solo fuentes verificadas",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Text(
                            text = "Oculta los avisos sin verificacion oficial.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Switch(
                        checked = verifiedOnly,
                        onCheckedChange = { verifiedOnly = it }
                    )
                }

                TextButton(
                    onClick = {
                        search = ""
                        category = null
                        verifiedOnly = false
                    }
                ) {
                    Text("Limpiar filtros")
                }
            }

            item {
                HorizontalDivider()

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (demoMode) {
                        "Ejemplos de prueba (${filtered.size})"
                    } else {
                        "Avisos cargados (${filtered.size})"
                    },
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            if (filtered.isEmpty()) {
                item {
                    OutlinedCard(
    colors = CardDefaults.outlinedCardColors(
        containerColor = Color.White.copy(alpha = 0.76f)
    ),
    border = BorderStroke(
        1.dp,
        Color.White.copy(alpha = 0.94f)
    ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Sin resultados",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = if (!demoMode && notices.isEmpty()) {
                                    "No hay una fuente de avisos conectada. Esto NO significa que no existan riesgos en tu zona."
                                } else {
                                    "No se encontraron resultados con los filtros actuales."
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(
                    items = filtered,
                    key = { it.id }
                ) { aviso ->
                    OutlinedCard(
    colors = CardDefaults.outlinedCardColors(
        containerColor = Color.White.copy(alpha = 0.76f)
    ),
    border = BorderStroke(
        1.dp,
        Color.White.copy(alpha = 0.94f)
    ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedNotice = aviso
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (demoMode) {
                                Text(
                                    text = "EJEMPLO FICTICIO",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.error,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Text(
                                text = aviso.category.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Text(
                                text = aviso.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = aviso.description,
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Text(
                                text = if (aviso.isOfficialVerified && !demoMode) {
                                    "Origen verificado"
                                } else {
                                    "Origen no verificado"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(
                                text = "Ver detalles",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            item {
                HorizontalDivider()

                Text(
                    text = "Informacion importante",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "AMPARA no sustituye los sistemas oficiales de alerta. Sigue siempre las indicaciones de las autoridades y los servicios de emergencia.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }

    selectedNotice?.let { aviso ->
        AlertDialog(
            onDismissRequest = {
                selectedNotice = null
            },
            title = {
                Text(aviso.title)
            },
            text = {
                Column(
                    modifier = Modifier
                        .heightIn(max = 420.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (demoMode) {
                        Text(
                            text = "SIMULACION - NO ES UNA ALERTA REAL",
                            color = MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Text(
                        text = "Categoria: ${aviso.category.label}"
                    )

                    Text(
                        text = aviso.description
                    )

                    HorizontalDivider()

                    Text(
                        text = "Fuente: ${aviso.source}"
                    )

                    Text(
                        text = if (demoMode) {
                            "Fecha: no aplica (simulacion)"
                        } else {
                            "Recibido: ${formatNoticeDate(aviso.issuedAtEpochMs)}"
                        }
                    )

                    Text(
                        text = if (aviso.isOfficialVerified && !demoMode) {
                            "Verificacion: origen oficial verificado"
                        } else {
                            "Verificacion: no verificada"
                        }
                    )

                    Text(
                        text = "Consulta siempre informacion oficial antes de tomar decisiones.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { selectedNotice = null }
                ) {
                    Text("Cerrar")
                }
            }
        )
    }
}

private fun formatNoticeDate(epochMillis: Long): String {
    if (epochMillis <= 0L) {
        return "No disponible"
    }

    return SimpleDateFormat(
        "dd/MM/yyyy HH:mm",
        Locale.getDefault()
    ).format(Date(epochMillis))
}

@Composable
private fun FirebasePushControl() {
    val context = LocalContext.current

    val configured = remember(context) {
        FirebaseApp.getApps(context).isNotEmpty()
    }

    val preferences = remember(context) {
        context.getSharedPreferences(
            "ampara_firebase_push",
            android.content.Context.MODE_PRIVATE
        )
    }

    var enabled by remember {
        mutableStateOf(
            preferences.getBoolean("enabled", false)
        )
    }

    var message by remember {
        mutableStateOf("")
    }

    fun activatePush() {
        try {
            FirebaseMessaging.getInstance()
                .isAutoInitEnabled = true

            preferences.edit()
                .putBoolean("enabled", true)
                .apply()

            enabled = true

            message = "Registro FCM solicitado. Para verificar la recepcion real, envia un mensaje de prueba desde tu proyecto Firebase."
        } catch (error: Exception) {
            message = "No se pudo activar Firebase: ${error.message ?: "Error desconocido"}"
        }
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                activatePush()
            } else {
                message = "Permiso de notificaciones denegado."
            }
        }

    OutlinedCard(
    colors = CardDefaults.outlinedCardColors(
        containerColor = Color.White.copy(alpha = 0.76f)
    ),
    border = BorderStroke(
        1.dp,
        Color.White.copy(alpha = 0.94f)
    ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Firebase Cloud Messaging",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = when {
                    !configured ->
                        "Sin configurar: falta conectar el proyecto Firebase."
                    enabled ->
                        "Registro de mensajes activado en este dispositivo."
                    else ->
                        "Firebase configurado. Puedes activar la recepcion de mensajes."
                },
                style = MaterialTheme.typography.bodyMedium
            )

            if (!configured) {
                Text(
                    text = "Registra com.ecoresilia.app en Firebase y agrega google-services.json en la carpeta app.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Button(
                    onClick = {
                        if (
                            android.os.Build.VERSION.SDK_INT >= 33 &&
                            context.checkSelfPermission(
                                android.Manifest.permission.POST_NOTIFICATIONS
                            ) != android.content.pm.PackageManager.PERMISSION_GRANTED
                        ) {
                            permissionLauncher.launch(
                                android.Manifest.permission.POST_NOTIFICATIONS
                            )
                        } else {
                            activatePush()
                        }
                    },
                    enabled = !enabled,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (enabled) {
                            "Recepcion activada"
                        } else {
                            "Activar notificaciones"
                        }
                    )
                }
            }

            if (message.isNotBlank()) {
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Text(
                text = "Los mensajes de Firebase no se consideran alertas oficiales verificadas. Debe validarse su origen.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}