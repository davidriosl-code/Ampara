package com.ecoresilia.app.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class CitizenReportStore(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences(
            "ampara_citizen_reports",
            Context.MODE_PRIVATE
        )

    private val state = MutableStateFlow(readReports())

    val reports: StateFlow<List<CitizenReport>> =
        state.asStateFlow()

    @Synchronized
    fun add(
        title: String,
        description: String,
        area: String,
        category: EmergencyNoticeCategory
    ): Boolean {
        if (!CitizenReportRules.isValid(title, description, area)) {
            return false
        }

        val newReport = CitizenReport(
            id = UUID.randomUUID().toString(),
            title = title.trim(),
            description = description.trim(),
            area = area.trim(),
            category = category,
            createdAtMs = System.currentTimeMillis()
        )

        return persist(
            (listOf(newReport) + state.value).take(25)
        )
    }

    @Synchronized
    fun delete(id: String): Boolean {
        val current = state.value
        val updated = current.filterNot { it.id == id }

        if (current.size == updated.size) {
            return false
        }

        return persist(updated)
    }

    private fun persist(items: List<CitizenReport>): Boolean {
        val array = JSONArray()

        items.forEach { report ->
            array.put(
                JSONObject()
                    .put("id", report.id)
                    .put("title", report.title)
                    .put("description", report.description)
                    .put("area", report.area)
                    .put("category", report.category.name)
                    .put("createdAtMs", report.createdAtMs)
            )
        }

        val saved = preferences.edit()
            .putString("items", array.toString())
            .commit()

        if (saved) {
            state.value = items
        }

        return saved
    }

    private fun readReports(): List<CitizenReport> {
        val raw = preferences.getString("items", "[]") ?: "[]"

        return runCatching {
            val array = JSONArray(raw)

            (0 until array.length()).mapNotNull { index ->
                val item = array.optJSONObject(index)
                    ?: return@mapNotNull null

                val title = item.optString("title")
                val description = item.optString("description")
                val area = item.optString("area")
                val id = item.optString("id")

                val category = EmergencyNoticeCategory.entries
                    .firstOrNull {
                        it.name == item.optString("category")
                    } ?: EmergencyNoticeCategory.OTROS

                if (
                    id.isBlank() ||
                    !CitizenReportRules.isValid(
                        title,
                        description,
                        area
                    )
                ) {
                    return@mapNotNull null
                }

                CitizenReport(
                    id = id,
                    title = title,
                    description = description,
                    area = area,
                    category = category,
                    createdAtMs = item.optLong("createdAtMs")
                )
            }.sortedByDescending {
                it.createdAtMs
            }.take(25)
        }.getOrDefault(emptyList())
    }
}