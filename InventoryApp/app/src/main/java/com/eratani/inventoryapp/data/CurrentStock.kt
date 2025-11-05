package com.eratani.inventoryapp.data

data class CurrentStock(
    val id: Int = 0,
    val name: String = "",
    val initialStock: Int = 0,
    val remainingStock: Int = 0,
    val image: String = "",
    val quantity: Int = 0
) {
    fun toTransactionProduct(): TransactionProduct {
        return TransactionProduct(
            productId = id,
            productName = name,
            quantity = quantity
        )
    }
}