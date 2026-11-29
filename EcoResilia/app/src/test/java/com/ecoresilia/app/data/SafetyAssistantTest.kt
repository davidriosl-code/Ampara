package com.ecoresilia.app.data

import org.junit.Assert.*
import org.junit.Test

class SafetyAssistantTest {

    private fun answer(text: String): String {
        return SafetyAssistant.respond(
            question = text,
            lastMessages = emptyList(),
            place = "Perú",
            familySize = 3
        )
    }

    @Test
    fun respondeSobreSismos() {
        assertTrue(
            answer("¿Qué hago en un sismo?")
                .contains("sismo", ignoreCase = true)
        )
    }

    @Test
    fun respondeSobreMochila() {
        assertTrue(
            answer("¿Qué llevo en mi mochila?")
                .contains("mochila", ignoreCase = true)
        )
    }

    @Test
    fun respondeSobreHuaicos() {
        assertTrue(
            answer("¿Qué hago ante un huaico?")
                .contains("huaico", ignoreCase = true)
        )
    }

    @Test
    fun respondeSobreMascotas() {
        assertTrue(
            answer("¿Cómo preparo a mis mascotas?")
                .contains("mascotas", ignoreCase = true)
        )
    }

    @Test
    fun detectaSolicitudUrgente() {
        val result = answer(
            "Estoy atrapado, necesito rescate"
        )

        assertTrue(
            result.contains("peligro inmediato", ignoreCase = true)
        )
    }

    @Test
    fun ofreceSugerenciasPreventivas() {
        assertTrue(SafetyAssistant.suggestions.isNotEmpty())
    }

    @Test
    fun reconoceFuentesOficiales() {
        val result = answer(
            "¿Cómo verifico una alerta oficial?"
        )

        assertTrue(
            result.contains("SENAMHI")
        )
    }
}