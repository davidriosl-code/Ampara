package com.ecoresilia.app.data

import org.junit.Assert.*
import org.junit.Test

class EmergencyBagModuleTest {

    @Test
    fun mochilaVaciaTieneProgresoCero() {
        val result = EmergencyBagSummary.from(emptyList())

        assertEquals(0, result.total)
        assertEquals(0, result.prepared)
        assertEquals(0, result.percentage)
        assertEquals(0f, result.progress, 0.001f)
    }

    @Test
    fun unArticuloDeDosPreparadoDaCincuentaPorCiento() {
        val items = listOf(
            EmergencyItem(id = 1, name = "Agua", prepared = true),
            EmergencyItem(id = 2, name = "Linterna", prepared = false)
        )

        val result = EmergencyBagSummary.from(items)

        assertEquals(2, result.total)
        assertEquals(1, result.prepared)
        assertEquals(50, result.percentage)
    }

    @Test
    fun todosLosArticulosPreparadosDanCienPorCiento() {
        val items = listOf(
            EmergencyItem(id = 1, name = "Agua", prepared = true),
            EmergencyItem(id = 2, name = "Radio", prepared = true)
        )

        assertEquals(100, EmergencyBagSummary.from(items).percentage)
    }

    @Test
    fun catalogoTieneVeintitresSugerencias() {
        assertEquals(23, EmergencyBagCatalog.essentials.size)
    }

    @Test
    fun catalogoTieneIdentificadoresUnicos() {
        val ids = EmergencyBagCatalog.essentials.map { it.id }

        assertEquals(ids.size, ids.distinct().size)
    }

    @Test
    fun catalogoTieneCategoriasYCantidadesValidas() {
        assertTrue(
            EmergencyBagCatalog.essentials.all {
                it.category in EmergencyBagCategories.names &&
                    it.quantity > 0 &&
                    it.name.isNotBlank()
            }
        )
    }

    @Test
    fun filtroMascotasSoloDevuelveMascotas() {
        val results = EmergencyBagCatalog.byCategory("Mascotas")

        assertTrue(results.isNotEmpty())
        assertTrue(results.all { it.category == "Mascotas" })
    }

    @Test
    fun filtroTodasDevuelveCatalogoCompleto() {
        assertEquals(
            EmergencyBagCatalog.essentials,
            EmergencyBagCatalog.byCategory("Todas")
        )
    }

    @Test
    fun noPermiteNombreVacio() {
        assertFalse(
            EmergencyBagRules.canSave("   ", "Agua", 1)
        )
    }

    @Test
    fun noPermiteNombreDemasiadoLargo() {
        assertFalse(
            EmergencyBagRules.canSave("A".repeat(81), "Agua", 1)
        )
    }

    @Test
    fun noPermiteCantidadesIncorrectas() {
        assertFalse(EmergencyBagRules.canSave("Agua", "Agua", 0))
        assertFalse(EmergencyBagRules.canSave("Agua", "Agua", -1))
        assertFalse(EmergencyBagRules.canSave("Agua", "Agua", 1000))
        assertFalse(EmergencyBagRules.canSave("Agua", "Agua", null))
    }

    @Test
    fun noPermiteCategoriaDesconocida() {
        assertFalse(
            EmergencyBagRules.canSave("Linterna", "Desconocida", 1)
        )
    }

    @Test
    fun permiteArticuloCorrecto() {
        assertTrue(
            EmergencyBagRules.canSave("Linterna", "Herramientas", 2)
        )
    }

    @Test
    fun perfilFamiliarCalculaPersonasSinContarMascotas() {
        val profile = HouseholdProfile(
            adults = 1,
            children = 2,
            babies = 1,
            olderAdults = 1,
            pets = 2
        )

        assertEquals(5, profile.people)
        assertTrue(profile.isValid())
    }

    @Test
    fun perfilSinPersonasEsInvalido() {
        assertFalse(HouseholdProfile(adults = 0).isValid())
    }

    @Test
    fun perfilConValoresNegativosEsInvalido() {
        assertFalse(HouseholdProfile(adults = -1).isValid())
        assertFalse(HouseholdProfile(pets = -1).isValid())
    }

    @Test
    fun perfilConMasDeVeintePersonasEsInvalido() {
        assertFalse(
            HouseholdProfile(adults = 20, children = 1).isValid()
        )
    }

    @Test
    fun recomendacionesSeAdaptanAFamiliasConMascotas() {
        val profile = HouseholdProfile(
            adults = 2,
            children = 1,
            babies = 1,
            olderAdults = 1,
            pets = 2
        )

        val recommendations = HouseholdRecommendations.forProfile(profile)

        assertTrue(recommendations.any { it.title == "Mascotas" })
        assertTrue(recommendations.any { it.title == "Articulos para bebes" })
        assertTrue(recommendations.any { it.title == "Preparacion para niños" })
        assertTrue(recommendations.any { it.title == "Adultos mayores" })
    }

    @Test(expected = IllegalArgumentException::class)
    fun recomendacionesRechazanPerfilInvalido() {
        HouseholdRecommendations.forProfile(
            HouseholdProfile(adults = 0)
        )
    }

    @Test
    fun guiaOfflineContieneSeccionesYContenido() {
        val sections = OfflineEmergencyGuide.sections

        assertEquals(6, sections.size)
        assertTrue(sections.any { it.title == "Durante un sismo" })
        assertTrue(sections.any { it.title == "Ante inundaciones" })

        assertTrue(
            sections.all { section ->
                section.title.isNotBlank() &&
                    section.instructions.isNotEmpty() &&
                    section.instructions.all { it.isNotBlank() }
            }
        )
    }
}