package com.ecoresilia.app.data

data class EmergencyItem(
    val id: Int = 0,
    val name: String,
    val prepared: Boolean = false,
    val category: String = "General",
    val quantity: Int = 1,
    val expiresOn: String = ""
)

object EmergencyBagCategories {
    val names = listOf(
        "Agua",
        "Alimentos",
        "Salud",
        "Documentos",
        "Herramientas",
        "Abrigo",
        "Higiene",
        "Mascotas",
        "General"
    )
}

data class EmergencyBagSummary(
    val total: Int,
    val prepared: Int
) {
    val progress: Float
        get() = if (total == 0) {
            0f
        } else {
            prepared.toFloat() / total
        }

    val percentage: Int
        get() = (progress * 100).toInt()

    companion object {
        fun from(items: List<EmergencyItem>): EmergencyBagSummary {
            return EmergencyBagSummary(
                total = items.size,
                prepared = items.count { it.prepared }
            )
        }
    }
}