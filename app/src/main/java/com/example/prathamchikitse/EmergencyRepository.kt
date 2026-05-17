package com.example.prathamchikitse

import android.content.Context
import org.json.JSONArray

class EmergencyRepository(private val context: Context) {
    fun getEmergencies(): List<Emergency> {
        val json = readAsset("emergencies.json")
        val array = JSONArray(json)
        return List(array.length()) { index ->
            val item = array.getJSONObject(index)
            Emergency(
                id = item.getInt("id"),
                titleEn = item.getString("title_en"),
                titleKn = item.getString("title_kn"),
                steps = item.getJSONArray("steps").toStringList(),
                dos = item.getJSONArray("dos").toStringList(),
                donts = item.getJSONArray("donts").toStringList()
            )
        }
    }

    fun getHospitals(): List<Hospital> {
        val json = readAsset("hospitals.json")
        val array = JSONArray(json)
        return List(array.length()) { index ->
            val item = array.getJSONObject(index)
            Hospital(
                name = item.getString("name"),
                type = item.getString("type"),
                distance = item.getString("distance"),
                phone = item.getString("phone")
            )
        }
    }

    private fun readAsset(fileName: String): String {
        return context.assets.open(fileName).bufferedReader().use { it.readText() }
    }

    private fun JSONArray.toStringList(): List<String> {
        return List(length()) { index -> getString(index) }
    }
}
