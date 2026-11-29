package com.ecoresilia.app.data

object EmergencyNoticeParser {

    fun parse(
        messageId: String?,
        data: Map<String, String>,
        notificationTitle: String? = null,
        notificationBody: String? = null,
        receivedAt: Long
    ): EmergencyNotice? {

        val title = (
            data["title"] ?: notificationTitle ?: ""
        ).trim().take(120)

        val body = (
            data["body"] ?: data["description"] ?:
                notificationBody ?: ""
        ).trim().take(1000)

        if (title.isBlank() || body.isBlank()) {
            return null
        }

        val category = EmergencyNoticeCategory.entries
            .firstOrNull {
                it.name.equals(
                    data["category"],
                    ignoreCase = true
                )
            } ?: EmergencyNoticeCategory.OTROS

        val cleanId = messageId
            ?.trim()
            ?.takeIf { it.isNotEmpty() }
            ?: "${receivedAt}-${title.hashCode()}"

        return EmergencyNotice(
            id = "fcm-$cleanId",
            title = title,
            description = body,
            category = category,
            source = "Firebase - procedencia no verificada",
            issuedAtEpochMs = receivedAt,
            isOfficialVerified = false
        )
    }
}