package com.ecoresilia.app.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class AmparaWeatherSceneTest {

    @Test
    fun codigoCeroEsSoleado() {
        assertEquals(
            AmparaSkyScene.SUNNY,
            AmparaWeatherScene.fromWmo(0)
        )
    }

    @Test
    fun parcialmenteNubladoNoEsLluvia() {
        assertEquals(
            AmparaSkyScene.PARTLY_CLOUDY,
            AmparaWeatherScene.fromWmo(2)
        )

        assertEquals(
            AmparaSkyScene.PARTLY_CLOUDY,
            AmparaWeatherScene.fromWmo(3)
        )
    }

    @Test
    fun lluviaSeIdentificaCorrectamente() {
        assertEquals(
            AmparaSkyScene.RAIN,
            AmparaWeatherScene.fromWmo(61)
        )
    }

    @Test
    fun tormentaUsaEscenaDeLluvia() {
        assertEquals(
            AmparaSkyScene.RAIN,
            AmparaWeatherScene.fromWmo(95)
        )
    }

    @Test
    fun nieveNoSeClasificaComoLluvia() {
        assertEquals(
            AmparaSkyScene.SNOW,
            AmparaWeatherScene.fromWmo(75)
        )
    }

    @Test
    fun datoSinConsultarEsDesconocido() {
        assertEquals(
            AmparaSkyScene.UNKNOWN,
            AmparaWeatherScene.fromWmo(null)
        )
    }

    @Test
    fun codigoInvalidoNoInventaClima() {
        assertEquals(
            AmparaSkyScene.UNKNOWN,
            AmparaWeatherScene.fromWmo(999)
        )
    }
}