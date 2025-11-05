package com.eratani.inventoryapp.data

import kotlinx.serialization.Serializable

@Serializable
data class StockProduct(
    val id: Int,
    val productName: String,
    val stock: Int,
    val image: String
)
