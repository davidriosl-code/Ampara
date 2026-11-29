package com.ecoresilia.app.data

import org.junit.Assert.*
import org.junit.Test

class AmparaIntegrationTest {

    private fun item(
        id: Int,
        prepared: Boolean
    ) = EmergencyItem(
        id = id,
        name = "Articulo $id",
        prepared = prepared
    )

    private fun notice(id: String) = EmergencyNotice(
        id = id,
        title = "Aviso de prueba",
        description = "Mensaje no verificado",
        category = EmergencyNoticeCategory.OTROS,
        source = "Prueba",
        issuedAtEpochMs = 1000L,
        isOfficialVerified = false
    )

    private fun report(id: String) = CitizenReport(
        id = id,
        title = "Reporte de prueba",
        description = "Descripcion suficientemente larga",
        area = "Arequipa",
        category = EmergencyNoticeCategory.LLUVIAS,
        createdAtMs = 1000L
    )

    @Test
    fun resumenVacioEsSeguro() {
        val result = AmparaIntegrationSummary.from(
            emptyList(),
            emptyList(),
            emptyList()
        )

        assertEquals(0, result.totalItems)
        assertEquals(0, result.preparationPercent)
        assertEquals(0, result.receivedNoticeCount)
        assertEquals(0, result.localReportCount)
    }

    @Test
    fun calculaPorcentajeDeMochila() {
        val result = AmparaIntegrationSummary.from(
            listOf(
                item(1, true),
                item(2, false),
                item(3, true),
                item(4, false)
            ),
            emptyList(),
            emptyList()
        )

        assertEquals(4, result.totalItems)
        assertEquals(2, result.preparedItems)
        assertEquals(50, result.preparationPercent)
    }

    @Test
    fun progresoCompletoEsCien() {
        val result = AmparaIntegrationSummary.from(
            listOf(item(1, true), item(2, true)),
            emptyList(),
            emptyList()
        )

        assertEquals(100, result.preparationPercent)
    }

    @Test
    fun separaMensajesDeReportes() {
        val result = AmparaIntegrationSummary.from(
            emptyList(),
            listOf(notice("n1"), notice("n2")),
            listOf(report("r1"))
        )

        assertEquals(2, result.receivedNoticeCount)
        assertEquals(1, result.localReportCount)
    }

    @Test
    fun guiaTieneContenido() {
        assertTrue(OfflineEmergencyGuide.sections.isNotEmpty())
        assertTrue(
            OfflineEmergencyGuide.sections.all {
                it.instructions.isNotEmpty()
            }
        )
    }

    @Test
    fun guiaIncluyeSismos() {
        assertTrue(
            OfflineEmergencyGuide.sections.any {
                it.title.contains("sismo", ignoreCase = true)
            }
        )
    }
}