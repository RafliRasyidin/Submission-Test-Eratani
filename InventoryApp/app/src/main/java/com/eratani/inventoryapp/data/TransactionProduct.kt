package com.eratani.inventoryapp.data

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class TransactionProduct @OptIn(ExperimentalUuidApi::class) constructor(
    val id: String = Uuid.toString(),
    val productId: Int = 0,
    val productName: String = "",
    val quantity: Int = 0,
)
