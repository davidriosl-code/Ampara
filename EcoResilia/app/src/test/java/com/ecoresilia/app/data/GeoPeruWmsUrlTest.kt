package com.ecoresilia.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GeoPeruWmsUrlTest {

    @Test
    fun calculaTeselaDelCentroDelMapa() {
        val resultado = GeoPeruWmsUrl.tileXY(
            0.0,
            0.0,
            1
        )

        assertEquals(1 to 1, resultado)
    }

    @Test
    fun generaLimitesGeograficosValidos() {
        val bbox = GeoPeruWmsUrl.bbox3857(
            0,
            0,
            0
        )

        val valores = bbox.split(",")
            .map { it.toDouble() }

        assertEquals(4, valores.size)

        assertTrue(valores[0] < valores[2])
        assertTrue(valores[1] < valores[3])
    }

    @Test
    fun generaSolicitudWmsConTransparencia() {
        val url = GeoPeruWmsUrl.getMapUrl(
            endpoint = "https://ejemplo.org/wms",
            layerName = "geoperu:inundacion",
            zoom = 1,
            x = 1,
            y = 1
        )

        assertTrue(url.startsWith("https://"))
        assertTrue(url.contains("REQUEST=GetMap"))
        assertTrue(url.contains("TRANSPARENT=TRUE"))
        assertTrue(url.contains("LAYERS=geoperu%3Ainundacion"))
        assertTrue(url.contains("SRS=EPSG%3A3857"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun rechazaNivelDeZoomInvalido() {
        GeoPeruWmsUrl.tileXY(
            0.0,
            0.0,
            25
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun rechazaCoordenadasNoNumericas() {
        GeoPeruWmsUrl.tileXY(
            Double.NaN,
            0.0,
            8
        )
    }
}