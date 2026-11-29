package com.ecoresilia.app.data

import org.junit.Assert.*
import org.junit.Test

class CitizenReportTest {

    private val reports = listOf(
        CitizenReport(
            id = "r1",
            title = "Lluvias intensas",
            description = "Acumulacion de agua en una calle",
            area = "Cercado",
            category = EmergencyNoticeCategory.LLUVIAS,
            createdAtMs = 1000L
        ),
        CitizenReport(
            id = "r2",
            title = "Posible huaico",
            description = "Movimiento de tierra observado",
            area = "Cayma",
            category = EmergencyNoticeCategory.DESLIZAMIENTO,
            createdAtMs = 3000L
        ),
        CitizenReport(
            id = "r3",
            title = "Otra lluvia",
            description = "Calle con mucha agua acumulada",
            area = "Yanahuara",
            category = EmergencyNoticeCategory.LLUVIAS,
            createdAtMs = 2000L
        )
    )

    @Test
    fun aceptaUnReporteCorrecto() {
        assertTrue(
            CitizenReportRules.isValid(
                title = "Lluvia en avenida",
                description = "Se observa acumulacion de agua",
                area = "Cercado"
            )
        )
    }

    @Test
    fun rechazaTituloMuyCorto() {
        assertFalse(
            CitizenReportRules.isValid(
                "A",
                "Descripcion suficientemente larga",
                "Arequipa"
            )
        )
    }

    @Test
    fun rechazaDescripcionVacia() {
        assertFalse(
            CitizenReportRules.isValid(
                "Reporte de prueba",
                "",
                "Cercado"
            )
        )
    }

    @Test
    fun rechazaZonaVacia() {
        assertFalse(
            CitizenReportRules.isValid(
                "Reporte de prueba",
                "Descripcion suficientemente larga",
                " "
            )
        )
    }

    @Test
    fun rechazaTextosExcesivamenteLargos() {
        assertFalse(
            CitizenReportRules.isValid(
                "A".repeat(81),
                "Descripcion suficientemente larga",
                "Arequipa"
            )
        )

        assertFalse(
            CitizenReportRules.isValid(
                "Reporte valido",
                "B".repeat(501),
                "Arequipa"
            )
        )
    }

    @Test
    fun filtraPorCategoriaLluvias() {
        val result = CitizenReportRules.filter(
            reports,
            category = EmergencyNoticeCategory.LLUVIAS
        )

        assertEquals(2, result.size)
        assertTrue(
            result.all {
                it.category == EmergencyNoticeCategory.LLUVIAS
            }
        )
    }

    @Test
    fun encuentraReportesPorDistrito() {
        val result = CitizenReportRules.filter(
            reports,
            query = "CAYMA"
        )

        assertEquals(listOf("r2"), result.map { it.id })
    }

    @Test
    fun encuentraPorTituloSinDistinguirMayusculas() {
        val result = CitizenReportRules.filter(
            reports,
            query = "huaico"
        )

        assertEquals(1, result.size)
        assertEquals("r2", result.first().id)
    }

    @Test
    fun ordenaPorFechaDescendente() {
        val result = CitizenReportRules.filter(reports)

        assertEquals(
            listOf("r2", "r3", "r1"),
            result.map { it.id }
        )
    }

    @Test
    fun combinaBusquedaYCategoria() {
        val result = CitizenReportRules.filter(
            reports,
            query = "Cercado",
            category = EmergencyNoticeCategory.LLUVIAS
        )

        assertEquals(listOf("r1"), result.map { it.id })
    }

    @Test
    fun busquedaSinResultadosRetornaListaVacia() {
        assertTrue(
            CitizenReportRules.filter(
                reports,
                query = "No existe"
            ).isEmpty()
        )
    }
}