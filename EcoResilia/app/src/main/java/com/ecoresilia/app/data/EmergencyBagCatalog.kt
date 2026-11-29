package com.ecoresilia.app.data

data class EmergencyBagSuggestion(
    val id: String,
    val name: String,
    val category: String,
    val quantity: Int,
    val unit: String,
    val detail: String
)

object EmergencyBagCatalog {

    val essentials: List<EmergencyBagSuggestion> = listOf(
        EmergencyBagSuggestion(
            "agua", "Agua potable", "Agua", 1,
            "reserva", "Adaptar la cantidad al numero de personas."
        ),
        EmergencyBagSuggestion(
            "botella", "Botella reutilizable", "Agua", 1,
            "unidad", "Mantener un recipiente limpio."
        ),
        EmergencyBagSuggestion(
            "conservas", "Alimentos no perecibles", "Alimentos", 1,
            "reserva", "Revisar fechas de vencimiento."
        ),
        EmergencyBagSuggestion(
            "barras", "Alimentos faciles de transportar", "Alimentos", 1,
            "reserva", "Considerar alergias y necesidades personales."
        ),
        EmergencyBagSuggestion(
            "abrelatas", "Abrelatas manual", "Herramientas", 1,
            "unidad", "Util si se guardan conservas."
        ),
        EmergencyBagSuggestion(
            "botiquin", "Botiquin de primeros auxilios", "Salud", 1,
            "unidad", "Revisar periodicamente los suministros."
        ),
        EmergencyBagSuggestion(
            "medicamentos", "Medicamentos personales", "Salud", 1,
            "reserva", "Solo los indicados para cada integrante."
        ),
        EmergencyBagSuggestion(
            "mascarillas", "Mascarillas de proteccion", "Salud", 1,
            "paquete", "Elegir segun las condiciones y necesidades."
        ),
        EmergencyBagSuggestion(
            "documentos", "Copias de documentos", "Documentos", 1,
            "carpeta", "Proteger de humedad y perdidas."
        ),
        EmergencyBagSuggestion(
            "contactos", "Lista de contactos de emergencia", "Documentos", 1,
            "lista", "Mantener telefonos importantes actualizados."
        ),
        EmergencyBagSuggestion(
            "linterna", "Linterna", "Herramientas", 1,
            "unidad", "Comprobar su funcionamiento."
        ),
        EmergencyBagSuggestion(
            "pilas", "Pilas de repuesto", "Herramientas", 1,
            "juego", "Compatibles con los equipos."
        ),
        EmergencyBagSuggestion(
            "radio", "Radio portatil", "Herramientas", 1,
            "unidad", "Preferir un equipo util sin internet."
        ),
        EmergencyBagSuggestion(
            "silbato", "Silbato", "Herramientas", 1,
            "unidad", "Puede ayudar a pedir atencion."
        ),
        EmergencyBagSuggestion(
            "manta", "Manta de abrigo", "Abrigo", 1,
            "unidad", "Adaptar al clima y a cada persona."
        ),
        EmergencyBagSuggestion(
            "ropa", "Ropa de cambio", "Abrigo", 1,
            "muda", "Considerar talla y condiciones climaticas."
        ),
        EmergencyBagSuggestion(
            "higiene", "Kit de higiene personal", "Higiene", 1,
            "kit", "Incluir articulos de uso individual."
        ),
        EmergencyBagSuggestion(
            "papel", "Papel higienico", "Higiene", 1,
            "paquete", "Guardar protegido de la humedad."
        ),
        EmergencyBagSuggestion(
            "mascota-alimento", "Alimento para mascotas", "Mascotas", 1,
            "reserva", "Adecuado para cada mascota."
        ),
        EmergencyBagSuggestion(
            "mascota-correa", "Correa o transportadora", "Mascotas", 1,
            "unidad", "Preparar un traslado seguro."
        ),
        EmergencyBagSuggestion(
            "mascota-agua", "Recipiente para mascotas", "Mascotas", 1,
            "unidad", "Mantener disponible para agua."
        ),
        EmergencyBagSuggestion(
            "efectivo", "Dinero en efectivo", "General", 1,
            "reserva", "Conservar en un lugar protegido."
        ),
        EmergencyBagSuggestion(
            "cargador", "Bateria externa para celular", "General", 1,
            "unidad", "Mantener cargada y revisar periodicamente."
        )
    )

    fun byCategory(category: String): List<EmergencyBagSuggestion> {
        return if (category == "Todas") {
            essentials
        } else {
            essentials.filter { it.category == category }
        }
    }
}