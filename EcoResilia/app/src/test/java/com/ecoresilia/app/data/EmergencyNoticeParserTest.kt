package com.ecoresilia.app.data

import org.junit.Assert.*
import org.junit.Test

class EmergencyNoticeParserTest {

    @Test
    fun creaAvisoDesdeDatosFirebase() {
        val result = EmergencyNoticeParser.parse(
            messageId = "abc123",
            data = mapOf(
                "title" to "Prueba de lluvia",
                "body" to "Mensaje de ensayo",
                "category" to "LLUVIAS"
            ),
            receivedAt = 123456L
        )

        assertNotNull(result)
        assertEquals("fcm-abc123", result!!.id)
        assertEquals(EmergencyNoticeCategory.LLUVIAS, result.category)
        assertEquals(123456L, result.issuedAtEpochMs)
    }

    @Test
    fun todosLosMensajesSeMarcanComoNoVerificados() {
        val result = EmergencyNoticeParser.parse(
            messageId = "test",
            data = mapOf(
                "title" to "Ejemplo",
                "body" to "Contenido",
                "verified" to "true",
                "source" to "Institucion oficial"
            ),
            receivedAt = 100L
        )

        assertNotNull(result)
        assertFalse(result!!.isOfficialVerified)
        assertTrue(result.source.contains("no verificada"))
    }

    @Test
    fun rechazaTitulosVacios() {
        val result = EmergencyNoticeParser.parse(
            messageId = null,
            data = mapOf("body" to "Sin titulo"),
            receivedAt = 100L
        )

        assertNull(result)
    }

    @Test
    fun rechazaMensajesSinContenido() {
        val result = EmergencyNoticeParser.parse(
            messageId = null,
            data = mapOf("title" to "Ejemplo"),
            receivedAt = 100L
        )

        assertNull(result)
    }

    @Test
    fun categoriasDesconocidasVanAOtros() {
        val result = EmergencyNoticeParser.parse(
            messageId = "otro",
            data = mapOf(
                "title" to "Ejemplo",
                "body" to "Contenido",
                "category" to "DESCONOCIDO"
            ),
            receivedAt = 100L
        )

        assertEquals(
            EmergencyNoticeCategory.OTROS,
            result!!.category
        )
    }

    @Test
    fun aceptaTitulosDeNotificacionesFirebase() {
        val result = EmergencyNoticeParser.parse(
            messageId = "notificacion",
            data = emptyMap(),
            notificationTitle = "Aviso de prueba",
            notificationBody = "Contenido de prueba",
            receivedAt = 100L
        )

        assertEquals("Aviso de prueba", result!!.title)
    }

    @Test
    fun limitaLongitudDelContenido() {
        val result = EmergencyNoticeParser.parse(
            messageId = "largo",
            data = mapOf(
                "title" to "A".repeat(300),
                "body" to "B".repeat(2000)
            ),
            receivedAt = 100L
        )

        assertEquals(120, result!!.title.length)
        assertEquals(1000, result.description.length)
    }
}