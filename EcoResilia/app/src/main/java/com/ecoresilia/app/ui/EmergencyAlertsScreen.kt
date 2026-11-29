package com.ecoresilia.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ecoresilia.app.data.EmergencyNotice
import com.ecoresilia.app.data.EmergencyNoticeCatalog

@Composable
fun EmergencyAlertsScreen(
    modifier: Modifier = Modifier,
    notices: List<EmergencyNotice> = emptyList()
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "Avisos de emergencia",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Text(
                text = "Consulta informacion de riesgos y preparacion.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        item {
            ElevatedCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Centro de avisos",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Modulo inicial de AMPARA para organizar avisos de emergencia.",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Text(
                        text = "La consulta de alertas oficiales en tiempo real todavia no esta disponible.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item {
            Text(
                text = "Avisos recibidos",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        if (notices.isEmpty()) {
            item {
                OutlinedCard(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Sin avisos cargados",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = "No hay una fuente conectada. Esto no significa que no existan riesgos en tu zona.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        } else {
            items(
                items = notices,
                key = { it.id }
            ) { aviso ->
                OutlinedCard(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = aviso.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )

                        Text(
                            text = aviso.category.label,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Text(
                            text = aviso.description,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Text(
                            text = "Fuente: ${aviso.source}",
                            style = MaterialTheme.typography.bodySmall
                        )

                        Text(
                            text = if (aviso.isOfficialVerified) {
                                "Fuente oficial verificada"
                            } else {
                                "Fuente no verificada"
                            },
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }

        item {
            Text(
                text = "Tipos de emergencia",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        items(
            items = EmergencyNoticeCatalog.categories,
            key = { it.name }
        ) { categoria ->
            OutlinedCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = categoria.label,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

        item {
            Text(
                text = "AMPARA no sustituye las alertas ni las instrucciones oficiales de las autoridades.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}