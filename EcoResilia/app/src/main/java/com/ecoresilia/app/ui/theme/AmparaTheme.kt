package com.ecoresilia.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Colores base de AMPARA. Se reutilizan en las pantallas de la aplicación.
 * Los efectos Liquid Glass se incorporarán progresivamente.
 */
object AmparaColors {
    val TurquesaProfundo = Color(0xFF103C48)
    val Turquesa = Color(0xFF085A69)
    val DoradoChampan = Color(0xFFE7C58A)
    val Ambar = Color(0xFFD58B4C)
    val BlancoPerla = Color(0xFFFBFDFD)
    val TextoSuave = Color(0xFFE4EDEB)
    val Superficie = Color(0xFF174956)
}

private val AmparaColorScheme = darkColorScheme(
    primary = AmparaColors.DoradoChampan,
    onPrimary = AmparaColors.TurquesaProfundo,
    secondary = AmparaColors.Ambar,
    onSecondary = AmparaColors.TurquesaProfundo,
    background = AmparaColors.TurquesaProfundo,
    onBackground = AmparaColors.BlancoPerla,
    surface = AmparaColors.Superficie,
    onSurface = AmparaColors.BlancoPerla,
    surfaceVariant = AmparaColors.Turquesa,
    onSurfaceVariant = AmparaColors.TextoSuave,
    outline = AmparaColors.DoradoChampan
)

@Composable
fun AmparaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AmparaColorScheme,
        content = content
    )
}
