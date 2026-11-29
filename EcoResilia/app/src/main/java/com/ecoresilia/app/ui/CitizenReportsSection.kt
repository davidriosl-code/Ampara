package com.ecoresilia.app.ui
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ecoresilia.app.data.CitizenReport
import com.ecoresilia.app.data.CitizenReportRules
import com.ecoresilia.app.data.CitizenReportStore
import com.ecoresilia.app.data.EmergencyNoticeCategory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CitizenReportsSection() {
    val context = LocalContext.current

    val store = remember(context) {
        CitizenReportStore(context.applicationContext)
    }

    val reports by store.reports.collectAsState()

    var showForm by remember {
        mutableStateOf(false)
    }

    var title by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    var area by remember {
        mutableStateOf("")
    }

    var category by remember {
        mutableStateOf(EmergencyNoticeCategory.OTROS)
    }

    var filterCategory by remember {
        mutableStateOf<EmergencyNoticeCategory?>(null)
    }

    var search by remember {
        mutableStateOf("")
    }

    var deleteTarget by remember {
        mutableStateOf<CitizenReport?>(null)
    }

    var status by remember {
        mutableStateOf("")
    }

    val visible = CitizenReportRules.filter(
        reports = reports,
        query = search,
        category = filterCategory
    )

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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Reportes ciudadanos",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Registra una observacion sobre un riesgo o emergencia en tu zona.",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "REGISTRO LOCAL: Estos reportes NO se envian a autoridades, NO se publican en internet y NO son alertas verificadas.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
                fontWeight = FontWeight.SemiBold
            )

            Button(
                onClick = {
                    title = ""
                    description = ""
                    area = ""
                    category = EmergencyNoticeCategory.OTROS
                    status = ""
                    showForm = true
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Crear reporte")
            }

            if (status.isNotBlank()) {
                Text(
                    text = status,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            HorizontalDivider()

            Text(
                text = "Mis reportes (${reports.size}/25)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            OutlinedTextField(
                value = search,
                onValueChange = { search = it.take(100) },
                label = { Text("Buscar mis reportes") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = filterCategory == null,
                    onClick = { filterCategory = null },
                    label = { Text("Todos") }
                )

                EmergencyNoticeCategory.entries.forEach { option ->
                    FilterChip(
                        selected = filterCategory == option,
                        onClick = { filterCategory = option },
                        label = { Text(option.label) }
                    )
                }
            }

            if (visible.isEmpty()) {
                Text(
                    text = if (reports.isEmpty()) {
                        "Todavia no tienes reportes guardados."
                    } else {
                        "No hay reportes para los filtros seleccionados."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            visible.forEach { report ->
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
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = report.category.label,
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.labelLarge
                        )

                        Text(
                            text = report.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = report.description,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Text(
                            text = "Zona indicada: ${report.area}",
                            style = MaterialTheme.typography.bodySmall
                        )

                        Text(
                            text = SimpleDateFormat(
                                "dd/MM/yyyy HH:mm",
                                Locale.getDefault()
                            ).format(Date(report.createdAtMs)),
                            style = MaterialTheme.typography.bodySmall
                        )

                        Text(
                            text = "Guardado localmente - No enviado - No verificado",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )

                        TextButton(
                            onClick = {
                                deleteTarget = report
                            }
                        ) {
                            Text("Eliminar reporte")
                        }
                    }
                }
            }

            Text(
                text = "Los datos permanecen en este dispositivo. Se eliminaran si borras los datos de la aplicacion o la desinstalas.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    if (showForm) {
        AlertDialog(
            onDismissRequest = {
                showForm = false
            },
            title = {
                Text("Nuevo reporte ciudadano")
            },
            text = {
                Column(
                    modifier = Modifier
                        .heightIn(max = 440.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Solo guardado local. No constituye una denuncia ni una alerta enviada a emergencias.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )

                    OutlinedTextField(
                        value = title,
                        onValueChange = {
                            title = it.take(80)
                        },
                        label = {
                            Text("Titulo (5 a 80 caracteres)")
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = area,
                        onValueChange = {
                            area = it.take(70)
                        },
                        label = {
                            Text("Zona o distrito")
                        },
                        placeholder = {
                            Text("Ejemplo: Cercado, Arequipa")
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "Tipo de emergencia",
                        style = MaterialTheme.typography.titleSmall
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        EmergencyNoticeCategory.entries.forEach { option ->
                            FilterChip(
                                selected = category == option,
                                onClick = { category = option },
                                label = {
                                    Text(option.label)
                                }
                            )
                        }
                    }

                    OutlinedTextField(
                        value = description,
                        onValueChange = {
                            description = it.take(500)
                        },
                        label = {
                            Text("Descripcion (15 a 500 caracteres)")
                        },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "No incluyas datos personales sensibles de otras personas.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                TextButton(
                    enabled = CitizenReportRules.isValid(
                        title,
                        description,
                        area
                    ),
                    onClick = {
                        val saved = store.add(
                            title = title,
                            description = description,
                            area = area,
                            category = category
                        )

                        if (saved) {
                            status = "Reporte guardado solo en este dispositivo."
                            showForm = false
                        } else {
                            status = "No se pudo guardar el reporte."
                        }
                    }
                ) {
                    Text("Guardar localmente")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showForm = false
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }

    deleteTarget?.let { report ->
        AlertDialog(
            onDismissRequest = {
                deleteTarget = null
            },
            title = {
                Text("Eliminar reporte")
            },
            text = {
                Text(
                    "¿Eliminar definitivamente el reporte '${report.title}' de este dispositivo?"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val deleted = store.delete(report.id)

                        status = if (deleted) {
                            "Reporte eliminado."
                        } else {
                            "No se pudo eliminar el reporte."
                        }

                        deleteTarget = null
                    }
                ) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        deleteTarget = null
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}