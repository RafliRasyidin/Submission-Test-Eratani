package com.eratani.inventoryapp.screens.stock

import androidx.compose.runtime.Stable
import com.eratani.inventoryapp.data.CurrentStock

@Stable
data class StockState(
    val products: List<CurrentStock> = emptyList()
)
