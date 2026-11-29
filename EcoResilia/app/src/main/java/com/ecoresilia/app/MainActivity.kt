package com.ecoresilia.app

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

/**
 * Pantalla básica de arranque.
 * La navegación y las pantallas Compose se incorporarán en las siguientes entregas.
 */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val bienvenida = TextView(this).apply {
            text = "AMPARA\nPrevención y preparación ante riesgos naturales"
            textSize = 22f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(8, 90, 105))
            setPadding(32, 32, 32, 32)
        }

        setContentView(bienvenida)
    }
}
