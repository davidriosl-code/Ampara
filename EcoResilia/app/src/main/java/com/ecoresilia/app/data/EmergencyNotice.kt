package com.ecoresilia.app.data

enum class EmergencyNoticeCategory(val label: String) {
    SISMO("Sismos"),
    INUNDACION("Inundaciones"),
    DESLIZAMIENTO("Deslizamientos y huaicos"),
    LLUVIAS("Lluvias intensas"),
    INCENDIO("Incendios"),
    OTROS("Otros eventos")
}

data class EmergencyNotice(
    val id: String,
    val title: String,
    val description: String,
    val category: EmergencyNoticeCategory,
    val source: String,
    val issuedAtEpochMs: Long,
    val isOfficialVerified: Boolean = false
)

object EmergencyNoticeCatalog {
    val categories = EmergencyNoticeCategory.entries.toList()
}