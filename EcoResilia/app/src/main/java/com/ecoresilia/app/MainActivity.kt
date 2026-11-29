package com.ecoresilia.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ecoresilia.app.ui.theme.AmparaTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.ecoresilia.app.ui.AmparaNavigation
import com.ecoresilia.app.ui.AmparaStartScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var mostrarBienvenida by rememberSaveable { mutableStateOf(true) }

            AmparaTheme {
                if (mostrarBienvenida) {
                    AmparaStartScreen(
                        onComenzar = { mostrarBienvenida = false }
                    )
                } else {
                    AmparaNavigation()
                }
            }
        }
    }
}
