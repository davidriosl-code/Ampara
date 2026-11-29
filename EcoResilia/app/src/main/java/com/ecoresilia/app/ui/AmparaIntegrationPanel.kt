package com.ecoresilia.app.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ecoresilia.app.data.AmparaIntegrationSummary

@Composable
fun AmparaIntegrationPanel(
    summary: AmparaIntegrationSummary,
    onMap: () -> Unit,
    onBag: () -> Unit,
    onAlerts: () -> Unit,
    onGuide: () -> Unit
) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.outlinedCardColors(
            containerColor = Color.White.copy(alpha = 0.84f)
        ),
        border = BorderStroke(
            1.dp,
            Color.White.copy(alpha = 0.95f)
        ),
        shape = RoundedCornerShape(26.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Mi centro de preparación",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Accesos rápidos y progreso familiar.",
                style = MaterialTheme.typography.bodyMedium
            )

            HorizontalDivider()

            Text(
                text = "Mochila: ${summary.preparedItems} de ${summary.totalItems} artículos preparados",
                style = MaterialTheme.typography.titleSmall
            )

            LinearProgressIndicator(
                progress = {
                    summary.preparationPercent / 100f
                },
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = "Progreso: ${summary.preparationPercent}%",
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Mensajes recibidos: ${summary.receivedNoticeCount}"
            )

            Text(
                text = "Reportes locales: ${summary.localReportCount}"
            )

            Text(
                text = "Los mensajes no se consideran alertas oficiales verificadas. Los reportes no se envían automáticamente.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = "Accesos rápidos",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onMap,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Mapa")
                }

                OutlinedButton(
                    onClick = onBag,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Mochila")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onAlerts,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Avisos")
                }

                OutlinedButton(
                    onClick = onGuide,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Guía")
                }
            }

            Text(
                text = "AMPARA no sustituye los servicios oficiales de emergencia.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}