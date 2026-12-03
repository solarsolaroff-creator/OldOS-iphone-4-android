package com.oldos.android.ui

import android.content.Context
import androidx.compose.runtime.mutableIntStateOf
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

data class ImportedAndroidApp(val name: String, val packageName: String)

object AndroidAppStore {
    val version = mutableIntStateOf(0)
    private fun file(context: Context) = File(context.filesDir, "imported_android_apps.json")

    fun load(context: Context): List<ImportedAndroidApp> {
        val f = file(context)
        if (!f.exists()) return emptyList()
        return runCatching {
            val arr = JSONArray(f.readText())
            List(arr.length()) { i ->
                val o = arr.getJSONObject(i)
                ImportedAndroidApp(o.optString("name"), o.optString("packageName"))
            }.filter { it.packageName.isNotBlank() }
        }.getOrElse { emptyList() }
    }

    fun add(context: Context, app: ImportedAndroidApp): List<ImportedAndroidApp> {
        val items = load(context).toMutableList()
        items.removeAll { it.packageName == app.packageName }
        items.add(0, app)
        val arr = JSONArray()
        items.forEach { arr.put(JSONObject().put("name", it.name).put("packageName", it.packageName)) }
        file(context).writeText(arr.toString())
        version.intValue++
        return items
    }
}
