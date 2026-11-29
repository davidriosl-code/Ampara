package com.ecoresilia.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.ecoresilia.app.data.EmergencyBagDatabase
import com.ecoresilia.app.data.FirebaseNoticeInbox
import com.ecoresilia.app.data.toBagEntity
import com.ecoresilia.app.data.toEmergencyItem
import kotlinx.coroutines.launch

private val secciones = listOf(
    "Inicio", "Mapa", "Mochila", "Avisos", "Asistente"
)

@Composable
fun AmparaNavigation() {
    var seleccion by rememberSaveable {
        mutableIntStateOf(0)
    }

    val context = LocalContext.current
    val database = remember(context) {
        EmergencyBagDatabase.get(context.applicationContext)
    }
    val dao = remember(database) { database.dao() }
    val storedItems by remember(dao) { dao.observeAll() }
        .collectAsState(initial = emptyList())
    val bagItems = storedItems.map { it.toEmergencyItem() }
    val scope = rememberCoroutineScope()

    val firebaseInbox = remember(context) {
        FirebaseNoticeInbox.observe(context.applicationContext)
    }
    val receivedNotices by firebaseInbox.collectAsState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                secciones.forEachIndexed { indice, nombre ->
                    NavigationBarItem(
                        selected = seleccion == indice,
                        onClick = { seleccion = indice },
                        icon = {
                            Text(
                                nombre.take(1),
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        label = {
                            Text(
                                nombre,
                                maxLines = 1,
                                style = MaterialTheme.typography.labelSmall
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }
    ) { padding ->
        if (seleccion == 0) {
            WeatherHomeScreen(
                modifier = Modifier.padding(padding)
            )
        } else if (seleccion == 1) {
            AmparaMapScreen(
                modifier = Modifier.padding(padding)
            )
        } else if (seleccion == 2) {
            EmergencyBagScreen(
                modifier = Modifier.padding(padding),
                bagItems = bagItems,
                onAdd = { item ->
                    scope.launch {
                        dao.insert(item.toBagEntity())
                    }
                },
                onUpdate = { item ->
                    scope.launch {
                        dao.update(item.toBagEntity())
                    }
                },
                onDelete = { item ->
                    scope.launch {
                        dao.delete(item.toBagEntity())
                    }
                }
            )
        } else if (seleccion == 3) {
            EmergencyAlertsScreen(
                modifier = Modifier.padding(padding),
                notices = receivedNotices
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = secciones[seleccion],
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Esta sección se incorporará en las próximas entregas.",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}