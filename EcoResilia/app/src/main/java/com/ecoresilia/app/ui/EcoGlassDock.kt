package com.ecoresilia.app.ui

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Backpack
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

/**
 * Dock original de AMPARA refinado:
 * - Capsula translucida sin sombra gris.
 * - Burbuja seleccionada animada.
 * - Brillo ambar suave.
 * - Navegacion accesible con semantica de pestañas.
 * - Avisos disponibles desde el corazon superior.
 */
@Composable
internal fun EcoGlassDock(
    selected: Int,
    onSelect: (Int) -> Unit
) {
    val pages: List<Triple<Int, String, ImageVector>> = listOf(
        Triple(0, "Inicio", Icons.Outlined.Home),
        Triple(1, "Mapa", Icons.Outlined.Map),
        Triple(2, "Mochila", Icons.Outlined.Backpack),
        Triple(4, "Asistente", Icons.Outlined.ChatBubbleOutline)
    )

    val capsule = RoundedCornerShape(38.dp)

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = 12.dp,
                end = 12.dp,
                top = 5.dp,
                bottom = 9.dp
            )
            .height(70.dp)
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xE8FFFFFF),
                        Color(0xB8F1F9FF),
                        Color(0xD8FFFFFF)
                    )
                ),
                capsule
            )
            .border(
                1.dp,
                Color.White.copy(alpha = 0.96f),
                capsule
            )
    ) {
        val cellWidth = maxWidth / pages.size
        val bubbleSize = 55.dp

        val activeIndex = pages.indexOfFirst {
            it.first == selected
        }

        val targetX = if (activeIndex < 0) {
            0.dp
        } else {
            cellWidth * activeIndex +
                (cellWidth - bubbleSize) / 2
        }

        val bubbleX by animateDpAsState(
            targetValue = targetX,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            ),
            label = "ampara-liquid-dock"
        )

        if (activeIndex >= 0) {
            Box(
                modifier = Modifier
                    .offset(
                        x = bubbleX,
                        y = 7.dp
                    )
                    .size(bubbleSize)
                    .background(
                        Brush.linearGradient(
                            listOf(
                                Color(0xFFFDFEFF),
                                Color(0xFFE9F6FF),
                                Color(0xFFFFEDD9)
                            )
                        ),
                        CircleShape
                    )
                    .border(
                        1.dp,
                        Color.White.copy(alpha = 0.98f),
                        CircleShape
                    )
            )
        }

        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            pages.forEach { (id, label, icon) ->
                val active = selected == id

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .selectable(
                            selected = active,
                            role = Role.Tab,
                            onClick = { onSelect(id) }
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = if (active) {
                            Color(0xFFE17A13)
                        } else {
                            Color(0xFF47728D)
                        }
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        text = label,
                        color = if (active) {
                            Color(0xFFD26F09)
                        } else {
                            Color(0xFF4B708A)
                        },
                        fontSize = 11.sp,
                        maxLines = 1,
                        fontWeight = if (active) {
                            FontWeight.SemiBold
                        } else {
                            FontWeight.Medium
                        }
                    )
                }
            }
        }
    }
}