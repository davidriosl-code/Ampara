package com.ecoresilia.app.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ecoresilia.app.data.OfflineEmergencyGuide

@Composable
fun AmparaOfflineGuideScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
    onBag: () -> Unit
) {
    var selectedIndex by rememberSaveable {
        mutableIntStateOf(0)
    }

    val sections = OfflineEmergencyGuide.sections
    val section = sections[selectedIndex]

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AmparaPageBanner(
            title = "Guía de emergencia",
            subtitle = "Preparación familiar sin conexión"
        )

        Text(
            text = "Consulta recomendaciones almacenadas en AMPARA, incluso sin internet."
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            sections.forEachIndexed { index, item ->
                FilterChip(
                    selected = selectedIndex == index,
                    onClick = { selectedIndex = index },
                    label = { Text(item.title) }
                )
            }
        }

        OutlinedCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = section.title,
                    style = MaterialTheme.typography.titleLarge
                )

                section.instructions.forEachIndexed { index, instruction ->
                    Text(
                        text = "${index + 1}. $instruction"
                    )
                }
            }
        }

        Button(
            onClick = onBag,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Revisar mi mochila")
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver al inicio")
        }

        Text(
            text = "Esta guía es orientativa y no sustituye las indicaciones de las autoridades.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}