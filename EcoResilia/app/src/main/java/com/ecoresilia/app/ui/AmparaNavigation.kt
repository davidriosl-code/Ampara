package com.ecoresilia.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ecoresilia.app.R
import com.ecoresilia.app.data.EmergencyBagDatabase
import com.ecoresilia.app.data.CitizenReportStore
import com.ecoresilia.app.data.AmparaIntegrationSummary
import com.ecoresilia.app.data.FirebaseNoticeInbox
import com.ecoresilia.app.data.toBagEntity
import com.ecoresilia.app.data.toEmergencyItem
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AmparaNavigation() {
    var seleccion by rememberSaveable {
        mutableIntStateOf(0)
    }

    val context = LocalContext.current

    val database = remember(context) {
        EmergencyBagDatabase.get(context.applicationContext)
    }

    val dao = remember(database) {
        database.dao()
    }

    val storedItems by remember(dao) {
        dao.observeAll()
    }.collectAsState(initial = emptyList())

    val bagItems = storedItems.map {
        it.toEmergencyItem()
    }

    val scope = rememberCoroutineScope()

    val firebaseInbox = remember(context) {
        FirebaseNoticeInbox.observe(context.applicationContext)
    }

    val receivedNotices by firebaseInbox.collectAsState()

    val reportStore = remember(context) {
        CitizenReportStore(context.applicationContext)
    }

    val localReports by reportStore.reports.collectAsState()

    val integrationSummary = AmparaIntegrationSummary.from(
        bagItems = bagItems,
        notices = receivedNotices,
        reports = localReports
    )

    BackHandler(
        enabled = seleccion == 3 || seleccion == 4 || seleccion == 5
    ) {
        seleccion = 0
    }

    AmparaTouchSurface(
        enabled = seleccion != 1
    ) {
        EcoLiquidBackdrop()

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Image(
                                painter = painterResource(R.drawable.ampara_mark),
                                contentDescription = "Simbolo de AMPARA",
                                modifier = Modifier.size(42.dp)
                            )

                            Column {
                                Text(
                                    text = "AMPARA",
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 2.sp,
                                    color = Color(0xFF123D4B),
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = when (seleccion) {
                                        0 -> "Preparate hoy, cuida a los tuyos"
                                        1 -> "Mapa y territorio"
                                        2 -> "Preparacion familiar"
                                        3 -> "Avisos y comunidad"
                                        5 -> "Guía sin conexión"
                                        else -> "Asistente"
                                    },
                                    color = Color(0xFF557C98),
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }
                    },
                    actions = {
                        LiquidShapeIconButton(
                            icon = Icons.Outlined.FavoriteBorder,
                            contentDescription = "Abrir avisos",
                            onClick = {
                                seleccion = 3
                            },
                            modifier = Modifier.padding(end = 10.dp),
                            shape = HeartLiquidShape,
                            size = 58.dp
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent
                    )
                )
            },
            bottomBar = {
                EcoGlassDock(
                    selected = seleccion,
                    onSelect = { seleccion = it }
                )
            }
        ) { padding ->
            when (seleccion) {
                0 -> WeatherHomeScreen(
                    modifier = Modifier.padding(padding),
                    summary = integrationSummary,
                    onMap = { seleccion = 1 },
                    onBag = { seleccion = 2 },
                    onAlerts = { seleccion = 3 },
                    onGuide = { seleccion = 5 }
                )

                1 -> AmparaMapScreen(
                    modifier = Modifier.padding(padding)
                )

                2 -> EmergencyBagScreen(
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

                3 -> EmergencyAlertsScreen(
                    modifier = Modifier.padding(padding),
                    notices = receivedNotices,
                    reportStore = reportStore
                )

                5 -> AmparaOfflineGuideScreen(
                    modifier = Modifier.padding(padding),
                    onBack = { seleccion = 0 },
                    onBag = { seleccion = 2 }
                )

                4 -> AmparaAssistantRoute(
                    modifier = Modifier.padding(padding)
                )

                else -> Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Asistente AMPARA",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "La integracion del asistente inteligente se realizara en la fase final de David.",
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}