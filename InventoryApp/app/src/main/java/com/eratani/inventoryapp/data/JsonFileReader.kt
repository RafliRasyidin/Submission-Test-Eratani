package com.eratani.inventoryapp.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

class JsonFileReader(val context: Context) {
    suspend inline fun <reified T> read(fileName: String): T? {
        return withContext(Dispatchers.IO) {
            runCatching {
                val jsonString = context.assets.open(fileName).bufferedReader().use { it.readText() }
                Json.decodeFromString<T>(jsonString)
            }.onFailure {
                it.printStackTrace()
            }.getOrNull()
        }
    }
}