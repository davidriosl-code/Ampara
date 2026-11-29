package com.ecoresilia.app.data

object EmergencyNoticeFilter {

    fun apply(
        notices: List<EmergencyNotice>,
        query: String = "",
        category: EmergencyNoticeCategory? = null,
        verifiedOnly: Boolean = false
    ): List<EmergencyNotice> {

        val search = query.trim()

        return notices.asSequence()
            .filter { notice ->
                category == null || notice.category == category
            }
            .filter { notice ->
                !verifiedOnly || notice.isOfficialVerified
            }
            .filter { notice ->
                search.isBlank() ||
                    notice.title.contains(search, ignoreCase = true) ||
                    notice.description.contains(search, ignoreCase = true) ||
                    notice.source.contains(search, ignoreCase = true) ||
                    notice.category.label.contains(search, ignoreCase = true)
            }
            .sortedWith(
                compareByDescending<EmergencyNotice> {
                    it.issuedAtEpochMs
                }.thenBy { it.id }
            )
            .toList()
    }
}