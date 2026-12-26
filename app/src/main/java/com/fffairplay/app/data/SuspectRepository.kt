package com.fffairplay.app.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject

class SuspectRepository(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _reports = MutableStateFlow(loadReports())
    val reports: StateFlow<List<SuspectReport>> = _reports.asStateFlow()

    fun addReport(report: SuspectReport) {
        val updated = listOf(report) + _reports.value
        persist(updated)
        _reports.value = updated
    }

    fun deleteReport(id: String) {
        val updated = _reports.value.filterNot { it.id == id }
        persist(updated)
        _reports.value = updated
    }

    fun clearAll() {
        persist(emptyList())
        _reports.value = emptyList()
    }

    fun countByUid(uid: String): Int =
        _reports.value.count { it.uid.trim() == uid.trim() && uid.isNotBlank() }

    private fun persist(list: List<SuspectReport>) {
        val arr = JSONArray()
        for (item in list) {
            val tags = JSONArray()
            item.hackTags.forEach { tags.put(it) }
            val obj = JSONObject().apply {
                put("id", item.id)
                put("uid", item.uid)
                put("ign", item.ign)
                put("mode", item.mode)
                put("server", item.server)
                put("hackTags", tags)
                put("suspicionScore", item.suspicionScore)
                put("notes", item.notes)
                put("hasClip", item.hasClip)
                put("timestampMs", item.timestampMs)
            }
            arr.put(obj)
        }
        prefs.edit().putString(KEY_REPORTS, arr.toString()).apply()
    }

    private fun loadReports(): List<SuspectReport> {
        val raw = prefs.getString(KEY_REPORTS, null) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val tagsArr = obj.optJSONArray("hackTags") ?: JSONArray()
                    val tags = buildList {
                        for (j in 0 until tagsArr.length()) {
                            add(tagsArr.getString(j))
                        }
                    }
                    add(
                        SuspectReport(
                            id = obj.getString("id"),
                            uid = obj.getString("uid"),
                            ign = obj.optString("ign", ""),
                            mode = obj.optString("mode", "BR Ranked"),
                            server = obj.optString("server", "India"),
                            hackTags = tags,
                            suspicionScore = obj.optInt("suspicionScore", 0),
                            notes = obj.optString("notes", ""),
                            hasClip = obj.optBoolean("hasClip", false),
                            timestampMs = obj.optLong("timestampMs", System.currentTimeMillis())
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    companion object {
        private const val PREFS_NAME = "fffairplay_store"
        private const val KEY_REPORTS = "suspect_reports_json"
    }
}
