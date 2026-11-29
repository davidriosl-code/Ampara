package com.ecoresilia.app.ui
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ecoresilia.app.data.HouseholdProfile
import com.ecoresilia.app.data.HouseholdProfileStore
import com.ecoresilia.app.data.HouseholdRecommendations
import com.ecoresilia.app.data.OfflineEmergencyGuide

@Composable
fun FamilyPreparednessSection() {
    val context = LocalContext.current

    val store = remember(context) {
        HouseholdProfileStore(context.applicationContext)
    }

    var profile by remember(store) {
        mutableStateOf(store.load())
    }

    var showFamily by rememberSaveable {
        mutableStateOf(false)
    }

    var showGuide by rememberSaveable {
        mutableStateOf(false)
    }

    fun updateProfile(next: HouseholdProfile) {
        if (next.isValid()) {
            profile = next
            store.save(next)
        }
    }

    val recommendations = remember(profile) {
        HouseholdRecommendations.forProfile(profile)
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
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
                    text = "Mi hogar",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${profile.people} personas y ${profile.pets} mascotas",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Personaliza las recomendaciones de tu mochila segun tu familia.",
                    style = MaterialTheme.typography.bodySmall
                )

                OutlinedButton(
                    onClick = { showFamily = !showFamily },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (showFamily) {
                            "Ocultar configuracion familiar"
                        } else {
                            "Configurar mi hogar"
                        }
                    )
                }

                if (showFamily) {
                    FamilyQuantityControl(
                        label = "Adultos",
                        value = profile.adults,
                        canDecrease = profile.adults > 0 && profile.people > 1,
                        canIncrease = profile.people < 20,
                        onDecrease = {
                            updateProfile(
                                profile.copy(adults = profile.adults - 1)
                            )
                        },
                        onIncrease = {
                            updateProfile(
                                profile.copy(adults = profile.adults + 1)
                            )
                        }
                    )

                    FamilyQuantityControl(
                        label = "Niños",
                        value = profile.children,
                        canDecrease = profile.children > 0 && profile.people > 1,
                        canIncrease = profile.people < 20,
                        onDecrease = {
                            updateProfile(
                                profile.copy(children = profile.children - 1)
                            )
                        },
                        onIncrease = {
                            updateProfile(
                                profile.copy(children = profile.children + 1)
                            )
                        }
                    )

                    FamilyQuantityControl(
                        label = "Bebés",
                        value = profile.babies,
                        canDecrease = profile.babies > 0 && profile.people > 1,
                        canIncrease = profile.people < 20,
                        onDecrease = {
                            updateProfile(
                                profile.copy(babies = profile.babies - 1)
                            )
                        },
                        onIncrease = {
                            updateProfile(
                                profile.copy(babies = profile.babies + 1)
                            )
                        }
                    )

                    FamilyQuantityControl(
                        label = "Adultos mayores",
                        value = profile.olderAdults,
                        canDecrease = profile.olderAdults > 0 && profile.people > 1,
                        canIncrease = profile.people < 20,
                        onDecrease = {
                            updateProfile(
                                profile.copy(
                                    olderAdults = profile.olderAdults - 1
                                )
                            )
                        },
                        onIncrease = {
                            updateProfile(
                                profile.copy(
                                    olderAdults = profile.olderAdults + 1
                                )
                            )
                        }
                    )

                    FamilyQuantityControl(
                        label = "Mascotas",
                        value = profile.pets,
                        canDecrease = profile.pets > 0,
                        canIncrease = profile.pets < 20,
                        onDecrease = {
                            updateProfile(
                                profile.copy(pets = profile.pets - 1)
                            )
                        },
                        onIncrease = {
                            updateProfile(
                                profile.copy(pets = profile.pets + 1)
                            )
                        }
                    )

                    Text(
                        text = "Solo guardamos cantidades en este dispositivo, no nombres de familiares.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                HorizontalDivider()

                Text(
                    text = "Recomendaciones para mi familia",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                recommendations.forEach { recommendation ->
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = recommendation.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Text(
                            text = recommendation.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Text(
                    text = "Estas recomendaciones son orientativas y deben adaptarse a cada hogar.",
                    style = MaterialTheme.typography.bodySmall
                )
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
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Guia de emergencia sin conexion",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Informacion de preparacion disponible incluso sin internet.",
                    style = MaterialTheme.typography.bodyMedium
                )

                Button(
                    onClick = { showGuide = !showGuide },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (showGuide) {
                            "Cerrar guia"
                        } else {
                            "Consultar guia"
                        }
                    )
                }

                if (showGuide) {
                    OfflineEmergencyGuide.sections.forEach { section ->
                        HorizontalDivider()

                        Text(
                            text = section.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )

                        section.instructions.forEach { instruction ->
                            Text(
                                text = "• $instruction",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Text(
                        text = "En una emergencia, sigue siempre las indicaciones oficiales y solicita ayuda a los servicios de emergencia cuando sea necesario.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
private fun FamilyQuantityControl(
    label: String,
    value: Int,
    canDecrease: Boolean,
    canIncrease: Boolean,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = label,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium
        )

        OutlinedButton(
            enabled = canDecrease,
            onClick = onDecrease,
            contentPadding = PaddingValues(horizontal = 12.dp)
        ) {
            Text("−")
        }

        Text(
            text = value.toString(),
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedButton(
            enabled = canIncrease,
            onClick = onIncrease,
            contentPadding = PaddingValues(horizontal = 12.dp)
        ) {
            Text("+")
        }
    }
}