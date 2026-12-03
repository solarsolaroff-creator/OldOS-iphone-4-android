package com.oldos.android.ui

import android.content.Context
import androidx.compose.runtime.mutableIntStateOf
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

data class ImportedIpa(val name: String, val path: String)

object IpaStore {
    val version = mutableIntStateOf(0)
    private fun file(context: Context) = File(context.filesDir, "imported_ipas.json")

    fun load(context: Context): MutableList<ImportedIpa> {
        val f = file(context)
        if (!f.exists()) return mutableListOf()
        return runCatching {
            val arr = JSONArray(f.readText())
            MutableList(arr.length()) { i ->
                val o = arr.getJSONObject(i)
                ImportedIpa(o.optString("name"), o.optString("path"))
            }.filter { it.path.isNotBlank() }.toMutableList()
        }.getOrElse { mutableListOf() }
    }

    fun save(context: Context, items: List<ImportedIpa>) {
        val arr = JSONArray()
        items.forEach {
            arr.put(JSONObject().put("name", it.name).put("path", it.path))
        }
        file(context).writeText(arr.toString())
    }

    fun add(context: Context, ipa: ImportedIpa): List<ImportedIpa> {
        val items = load(context)
        items.removeAll { it.path == ipa.path || it.name == ipa.name }
        items.add(0, ipa)
        save(context, items)
        version.intValue++
        return items
    }
}
