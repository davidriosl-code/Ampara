package com.ecoresilia.app.data

object EmergencyBagRules {

    const val MAX_NAME_LENGTH = 80
    const val MAX_QUANTITY = 999

    fun canSave(
        name: String,
        category: String,
        quantity: Int?
    ): Boolean {
        val cleanName = name.trim()

        return cleanName.isNotEmpty() &&
            cleanName.length <= MAX_NAME_LENGTH &&
            category in EmergencyBagCategories.names &&
            quantity != null &&
            quantity in 1..MAX_QUANTITY
    }
}