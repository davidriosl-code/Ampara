package com.ecoresilia.app.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.json.JSONArray
import org.json.JSONObject

object FirebaseNoticeInbox {

    private const val PREFS = "ampara_fcm_notice_inbox"
    private const val KEY = "received_notices"

    private val state = MutableStateFlow<List<EmergencyNotice>>(
        emptyList()
    )

    @Synchronized
    fun observe(context: Context): StateFlow<List<EmergencyNotice>> {
        state.value = load(context)
        return state
    }

    @Synchronized
    fun save(context: Context, notice: EmergencyNotice) {
        val current = load(context)

        val updated = (
            listOf(notice.copy(isOfficialVerified = false)) +
                current.filter { it.id != notice.id }
        ).sortedByDescending { it.issuedAtEpochMs }
            .take(50)

        val array = JSONArray()

        updated.forEach { item ->
            array.put(
                JSONObject()
                    .put("id", item.id)
                    .put("title", item.title)
                    .put("body", item.description)
                    .put("category", item.category.name)
                    .put("source", item.source)
                    .put("time", item.issuedAtEpochMs)
            )
        }

        context.applicationContext
            .getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY, array.toString())
            .apply()

        state.value = updated
    }

    private fun load(context: Context): List<EmergencyNotice> {
        val raw = context.applicationContext
            .getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY, "[]") ?: "[]"

        return runCatching {
            val array = JSONArray(raw)

            (0 until array.length()).mapNotNull { index ->
                val item = array.optJSONObject(index)
                    ?: return@mapNotNull null

                val category = EmergencyNoticeCategory.entries
                    .firstOrNull {
                        it.name == item.optString("category")
                    } ?: EmergencyNoticeCategory.OTROS

                val id = item.optString("id")
                val title = item.optString("title")

                if (id.isBlank() || title.isBlank()) {
                    return@mapNotNull null
                }

                EmergencyNotice(
                    id = id,
                    title = title,
                    description = item.optString("body"),
                    category = category,
                    source = item.optString(
                        "source",
                        "Origen no verificado"
                    ),
                    issuedAtEpochMs = item.optLong("time"),
                    isOfficialVerified = false
                )
            }
        }.getOrDefault(emptyList())
    }
}