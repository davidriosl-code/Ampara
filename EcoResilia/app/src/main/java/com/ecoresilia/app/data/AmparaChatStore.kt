package com.ecoresilia.app.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class AmparaChatStore(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences(
            "ampara_assistant_history",
            Context.MODE_PRIVATE
        )

    fun read(): List<ChatMessage> = runCatching {
        val raw = preferences.getString("history", "[]") ?: "[]"
        val array = JSONArray(raw)

        (0 until array.length()).mapNotNull { index ->
            val item = array.optJSONObject(index)
                ?: return@mapNotNull null

            val role = item.optString("role")
            val text = item.optString("text").take(3500)

            if (
                role !in listOf(
                    "user",
                    "assistant",
                    "assistant_ai"
                ) || text.isBlank()
            ) {
                return@mapNotNull null
            }

            ChatMessage(
                id = item.optLong("id"),
                role = role,
                text = text
            )
        }.takeLast(40)
    }.getOrDefault(emptyList())

    fun save(messages: List<ChatMessage>) {
        val array = JSONArray()

        messages.takeLast(40).forEach { message ->
            array.put(
                JSONObject()
                    .put("id", message.id)
                    .put("role", message.role)
                    .put("text", message.text.take(3500))
            )
        }

        preferences.edit()
            .putString("history", array.toString())
            .apply()
    }

    fun clear() {
        preferences.edit().remove("history").apply()
    }
}