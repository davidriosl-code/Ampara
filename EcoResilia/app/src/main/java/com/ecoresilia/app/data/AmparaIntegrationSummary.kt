package com.ecoresilia.app.data

data class AmparaIntegrationSummary(
    val totalItems: Int,
    val preparedItems: Int,
    val preparationPercent: Int,
    val receivedNoticeCount: Int,
    val localReportCount: Int
) {
    companion object {
        fun from(
            bagItems: List<EmergencyItem>,
            notices: List<EmergencyNotice>,
            reports: List<CitizenReport>
        ): AmparaIntegrationSummary {
            val bag = EmergencyBagSummary.from(bagItems)

            return AmparaIntegrationSummary(
                totalItems = bag.total,
                preparedItems = bag.prepared,
                preparationPercent = bag.percentage,
                receivedNoticeCount = notices.size,
                localReportCount = reports.size
            )
        }
    }
}