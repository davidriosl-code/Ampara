package com.ecoresilia.app.ui
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ecoresilia.app.data.EmergencyBagCatalog
import com.ecoresilia.app.data.EmergencyBagRules
import com.ecoresilia.app.data.EmergencyBagCategories
import com.ecoresilia.app.data.EmergencyBagSummary
import com.ecoresilia.app.data.EmergencyItem

@Composable
fun EmergencyBagScreen(
    modifier: Modifier = Modifier,
    bagItems: List<EmergencyItem>,
    onAdd: (EmergencyItem) -> Unit,
    onUpdate: (EmergencyItem) -> Unit,
    onDelete: (EmergencyItem) -> Unit
) {
    var categoriaSeleccionada by rememberSaveable {
        mutableStateOf("Todas")
    }

    var mostrarEditor by remember {
        mutableStateOf(false)
    }

    var itemEditando by remember {
        mutableStateOf<EmergencyItem?>(null)
    }

    var itemEliminar by remember {
        mutableStateOf<EmergencyItem?>(null)
    }

    var nombre by remember {
        mutableStateOf("")
    }

    var categoria by remember {
        mutableStateOf("General")
    }

    var cantidadTexto by remember {
        mutableStateOf("1")
    }

    val resumen = EmergencyBagSummary.from(bagItems)

    val recomendaciones = EmergencyBagCatalog.byCategory(
        categoriaSeleccionada
    )

    fun abrirEditor(item: EmergencyItem? = null) {
        itemEditando = item?.takeIf { it.id > 0 }
        nombre = item?.name ?: ""
        categoria = item?.category ?: "General"
        cantidadTexto = (item?.quantity ?: 1).toString()
        mostrarEditor = true
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            AmparaPageBanner(
                title = "Mochila familiar",
                subtitle = "Organiza lo esencial para una emergencia"
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Mochila de emergencia",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Text(
                text = "Organiza los articulos de tu mochila y controla tu preparacion.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        item {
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
                    Text(
                        text = "Mi mochila",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "${resumen.prepared} de ${resumen.total} articulos preparados"
                    )

                    Text(
                        text = "${resumen.percentage}%",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    LinearProgressIndicator(
                        progress = { resumen.progress },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = { abrirEditor() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Agregar articulo")
                    }

                    Text(
                        text = "El progreso es orientativo y no certifica una mochila completa.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item {
            FamilyPreparednessSection()
        }

        item {
            Text(
                text = "Mis articulos (${bagItems.size})",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        if (bagItems.isEmpty()) {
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
                    Text(
                        text = "Todavia no has registrado articulos. Puedes crearlos o agregarlos desde el catalogo.",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }

        items(
            items = bagItems,
            key = { "own_${it.id}" }
        ) { articulo ->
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
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = articulo.name,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )

                            Text(
                                text = "${articulo.category} - Cantidad: ${articulo.quantity}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Checkbox(
                            checked = articulo.prepared,
                            onCheckedChange = { marcado ->
                                onUpdate(
                                    articulo.copy(prepared = marcado)
                                )
                            }
                        )
                    }

                    Text(
                        text = if (articulo.prepared) {
                            "Preparado"
                        } else {
                            "Pendiente"
                        },
                        color = if (articulo.prepared) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { abrirEditor(articulo) }
                        ) {
                            Text("Editar")
                        }

                        TextButton(
                            onClick = { itemEliminar = articulo }
                        ) {
                            Text(
                                text = "Eliminar",
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }

        item {
            HorizontalDivider()

            Text(
                text = "Catalogo de articulos esenciales",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "${EmergencyBagCatalog.essentials.size} sugerencias disponibles",
                style = MaterialTheme.typography.bodySmall
            )
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                (listOf("Todas") + EmergencyBagCategories.names).forEach { opcion ->
                    FilterChip(
                        selected = categoriaSeleccionada == opcion,
                        onClick = { categoriaSeleccionada = opcion },
                        label = { Text(opcion) }
                    )
                }
            }
        }

        items(
            items = recomendaciones,
            key = { "catalog_${it.id}" }
        ) { sugerencia ->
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
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = sugerencia.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    Text(
                        text = "${sugerencia.category} - ${sugerencia.detail}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    OutlinedButton(
                        onClick = {
                            abrirEditor(
                                EmergencyItem(
                                    name = sugerencia.name,
                                    category = sugerencia.category,
                                    quantity = sugerencia.quantity
                                )
                            )
                        }
                    ) {
                        Text("Agregar a mi mochila")
                    }
                }
            }
        }

        item {
            Text(
                text = "Los articulos se guardan automaticamente en este dispositivo y estan disponibles sin conexion.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    if (mostrarEditor) {
        val cantidad = cantidadTexto.toIntOrNull()
        val valido = EmergencyBagRules.canSave(
            nombre,
            categoria,
            cantidad
        )

        AlertDialog(
            onDismissRequest = { mostrarEditor = false },
            title = {
                Text(
                    if (itemEditando == null) {
                        "Agregar articulo"
                    } else {
                        "Editar articulo"
                    }
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = nombre,
                        onValueChange = {
                            nombre = it.take(80)
                        },
                        label = { Text("Nombre") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = cantidadTexto,
                        onValueChange = { entrada ->
                            cantidadTexto = entrada
                                .filter { it.isDigit() }
                                .take(3)
                        },
                        label = { Text("Cantidad (1 a 999)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "Categoria",
                        style = MaterialTheme.typography.titleSmall
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        EmergencyBagCategories.names.forEach { opcion ->
                            FilterChip(
                                selected = categoria == opcion,
                                onClick = { categoria = opcion },
                                label = { Text(opcion) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = valido,
                    onClick = {
                        val nombreFinal = nombre.trim()
                        val numero = cantidadTexto.toIntOrNull()

                        if (numero != null && EmergencyBagRules.canSave(nombreFinal, categoria, numero)) {
                            val existente = itemEditando

                            if (existente == null) {
                                onAdd(
                                    EmergencyItem(
                                        name = nombreFinal,
                                        category = categoria,
                                        quantity = numero
                                    )
                                )
                            } else {
                                onUpdate(
                                    existente.copy(
                                        name = nombreFinal,
                                        category = categoria,
                                        quantity = numero
                                    )
                                )
                            }

                            mostrarEditor = false
                        }
                    }
                ) {
                    Text("Guardar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { mostrarEditor = false }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }

    val pendienteEliminar = itemEliminar

    if (pendienteEliminar != null) {
        AlertDialog(
            onDismissRequest = { itemEliminar = null },
            title = { Text("Eliminar articulo") },
            text = {
                Text(
                    "Deseas eliminar ${pendienteEliminar.name} de tu mochila?"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDelete(pendienteEliminar)
                        itemEliminar = null
                    }
                ) {
                    Text(
                        text = "Eliminar",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { itemEliminar = null }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}