package com.eratani.searchapp

import kotlin.math.min
import kotlin.math.sqrt

class SearchAlgorithm {

    var executionTime: Long = 0
        private set

    fun linearSearch(key: String): String {
        val startTime = System.currentTimeMillis()
        for (item in collections) {
            if (item.lowercase() == key.lowercase()) {
                val endTime = System.currentTimeMillis()
                executionTime = endTime - startTime
                return item
            }
        }
        executionTime = System.currentTimeMillis() - startTime
        return ""
    }

    fun binarySearch(key: String): String {
        val startTime = System.currentTimeMillis()
        var low = 0
        var high = collections.size - 1
        while (low <= high) {
            val mid = (low + high) / 2
            val item = collections[mid]
            if (item.lowercase() == key.lowercase()) {
                val endTime = System.currentTimeMillis()
                executionTime = endTime - startTime
                return item
            }
            if (item.lowercase() < key.lowercase()) low = mid + 1
            else high = mid - 1
        }
        val endTime = System.currentTimeMillis()
        executionTime = endTime - startTime
        return ""
    }

    fun jumpSearch(key: String): String {
        val startTime = System.currentTimeMillis()
        val n = collections.size
        var step = sqrt(n.toDouble()).toInt()
        var prev = 0

        while (collections[min(step, n) - 1].lowercase() < key.lowercase()) {
            prev = step
            step += sqrt(n.toDouble()).toInt()
            if (prev >= n) {
                executionTime = System.currentTimeMillis() - startTime
                return ""
            }
        }

        while (prev < min(step, n)) {
            if (collections[prev].lowercase() == key.lowercase()) {
                executionTime = System.currentTimeMillis() - startTime
                return collections[prev]
            }
            prev++
        }

        executionTime = System.currentTimeMillis() - startTime
        return ""
    }

    val collections = listOf(
        "Apple",
        "Apricot",
        "Avocado",
        "Banana",
        "Blackberry",
        "Blueberry",
        "Cantaloupe",
        "Cherry",
        "Clementine",
        "Coconut",
        "Cranberry",
        "Date",
        "Dragonfruit",
        "Durian",
        "Elderberry",
        "Fig",
        "Grape",
        "Grapefruit",
        "Guava",
        "Honeydew",
        "Jackfruit",
        "Kiwi",
        "Lemon",
        "Lime",
        "Lychee",
        "Mango",
        "Nectarine",
        "Orange",
        "Papaya",
        "Passionfruit",
        "Peach",
        "Pear",
        "Pineapple",
        "Plum",
        "Pomegranate",
        "Raspberry",
        "Strawberry",
        "Tangerine",
        "Watermelon"
    ).sorted()


}