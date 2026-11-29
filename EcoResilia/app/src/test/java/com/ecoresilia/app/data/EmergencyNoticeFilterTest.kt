package com.ecoresilia.app.data

import org.junit.Assert.*
import org.junit.Test

class EmergencyNoticeFilterTest {

    private val notices = listOf(
        EmergencyNotice(
            id = "s1",
            title = "Sismo de prueba",
            description = "Ejercicio educativo",
            category = EmergencyNoticeCategory.SISMO,
            source = "Fuente A",
            issuedAtEpochMs = 1000L,
            isOfficialVerified = false
        ),
        EmergencyNotice(
            id = "l1",
            title = "Lluvia de prueba",
            description = "Ejercicio preventivo",
            category = EmergencyNoticeCategory.LLUVIAS,
            source = "Fuente B",
            issuedAtEpochMs = 3000L,
            isOfficialVerified = true
        ),
        EmergencyNotice(
            id = "s2",
            title = "Otro sismo de prueba",
            description = "Simulacion",
            category = EmergencyNoticeCategory.SISMO,
            source = "Fuente C",
            issuedAtEpochMs = 2000L,
            isOfficialVerified = true
        )
    )

    @Test
    fun ordenaAvisosPorFechaDescendente() {
        val results = EmergencyNoticeFilter.apply(notices)

        assertEquals(
            listOf("l1", "s2", "s1"),
            results.map { it.id }
        )
    }

    @Test
    fun filtraPorCategoria() {
        val results = EmergencyNoticeFilter.apply(
            notices,
            category = EmergencyNoticeCategory.SISMO
        )

        assertEquals(2, results.size)
        assertTrue(
            results.all {
                it.category == EmergencyNoticeCategory.SISMO
            }
        )
    }

    @Test
    fun buscaSinDistinguirMayusculas() {
        val results = EmergencyNoticeFilter.apply(
            notices,
            query = "SISMO"
        )

        assertEquals(2, results.size)
    }

    @Test
    fun buscaPorFuente() {
        val results = EmergencyNoticeFilter.apply(
            notices,
            query = "Fuente B"
        )

        assertEquals(listOf("l1"), results.map { it.id })
    }

    @Test
    fun filtraSoloVerificados() {
        val results = EmergencyNoticeFilter.apply(
            notices,
            verifiedOnly = true
        )

        assertEquals(2, results.size)
        assertTrue(results.all { it.isOfficialVerified })
    }

    @Test
    fun combinaCategoriaYVerificacion() {
        val results = EmergencyNoticeFilter.apply(
            notices,
            category = EmergencyNoticeCategory.SISMO,
            verifiedOnly = true
        )

        assertEquals(listOf("s2"), results.map { it.id })
    }

    @Test
    fun retornaVacioSiNoHayCoincidencias() {
        val results = EmergencyNoticeFilter.apply(
            notices,
            query = "No existe este aviso"
        )

        assertTrue(results.isEmpty())
    }

    @Test
    fun modoDemoNoContieneAvisosVerificados() {
        assertTrue(
            EmergencyNoticeSamples.examples.isNotEmpty()
        )

        assertTrue(
            EmergencyNoticeSamples.examples.all {
                !it.isOfficialVerified &&
                    it.source.contains("SIMULACION") &&
                    it.issuedAtEpochMs == 0L &&
                    it.id.startsWith("demo-")
            }
        )
    }

    @Test
    fun modoDemoTieneIdentificadoresUnicos() {
        val examples = EmergencyNoticeSamples.examples

        assertEquals(
            examples.size,
            examples.map { it.id }.distinct().size
        )
    }
}