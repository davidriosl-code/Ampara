package com.ecoresilia.app.data

data class CitizenReport(
    val id: String,
    val title: String,
    val description: String,
    val area: String,
    val category: EmergencyNoticeCategory,
    val createdAtMs: Long
)

object CitizenReportRules {

    fun isValid(
        title: String,
        description: String,
        area: String
    ): Boolean {
        return title.trim().length in 5..80 &&
            description.trim().length in 15..500 &&
            area.trim().length in 3..70
    }

    fun filter(
        reports: List<CitizenReport>,
        query: String = "",
        category: EmergencyNoticeCategory? = null
    ): List<CitizenReport> {
        val term = query.trim()

        return reports.filter { report ->
            (category == null || report.category == category) &&
                (
                    term.isBlank() ||
                        report.title.contains(term, ignoreCase = true) ||
                        report.description.contains(term, ignoreCase = true) ||
                        report.area.contains(term, ignoreCase = true) ||
                        report.category.label.contains(term, ignoreCase = true)
                )
        }.sortedWith(
            compareByDescending<CitizenReport> {
                it.createdAtMs
            }.thenBy { it.id }
        )
    }
}