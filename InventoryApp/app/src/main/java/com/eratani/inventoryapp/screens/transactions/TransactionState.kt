package com.eratani.inventoryapp.screens.transactions

import androidx.compose.runtime.Stable
import com.eratani.inventoryapp.data.CurrentStock

@Stable
data class TransactionState(
    val transactions: List<CurrentStock> = emptyList(),
    val enabledSaveButton: Boolean = false,
)
