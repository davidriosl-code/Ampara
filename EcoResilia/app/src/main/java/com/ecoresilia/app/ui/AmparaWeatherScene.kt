package com.ecoresilia.app.ui

enum class AmparaSkyScene {
    SUNNY,
    PARTLY_CLOUDY,
    RAIN,
    SNOW,
    UNKNOWN
}

/**
 * Interpretacion visual de codigos WMO entregados
 * por Open-Meteo.
 *
 * Es una clasificacion de presentacion; no genera
 * nuevas predicciones ni alertas de emergencia.
 */
object AmparaWeatherScene {

    fun fromWmo(code: Int?): AmparaSkyScene =
        when (code) {
            0, 1 -> AmparaSkyScene.SUNNY

            2, 3, 45, 48 ->
                AmparaSkyScene.PARTLY_CLOUDY

            51, 53, 55, 56, 57,
            61, 63, 65, 66, 67,
            80, 81, 82,
            95, 96, 99 ->
                AmparaSkyScene.RAIN

            71, 73, 75, 77, 85, 86 ->
                AmparaSkyScene.SNOW

            else -> AmparaSkyScene.UNKNOWN
        }

    fun description(scene: AmparaSkyScene): String =
        when (scene) {
            AmparaSkyScene.SUNNY -> "Cielo despejado"
            AmparaSkyScene.PARTLY_CLOUDY -> "Nubosidad variable"
            AmparaSkyScene.RAIN -> "Lluvia o tormenta"
            AmparaSkyScene.SNOW -> "Nieve"
            AmparaSkyScene.UNKNOWN -> "Condiciones por consultar"
        }
}