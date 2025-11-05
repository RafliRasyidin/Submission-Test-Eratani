package com.eratani.inventoryapp.screens.stock

import androidx.lifecycle.ViewModel
import com.eratani.inventoryapp.data.CurrentStock
import com.eratani.inventoryapp.data.DataStock
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class StockViewModel : ViewModel() {

    private val _state = MutableStateFlow(StockState())
    val state = _state.asStateFlow()

    fun getStockInfo() {
        val initialStock = DataStock.products
        val transactions = DataStock.transactions
        val currentStocks = mutableListOf<CurrentStock>()

        val totalTransactionsProductMap = mutableMapOf<Int, Int>()
        for (transaction in transactions) {
            val currentSold = totalTransactionsProductMap.getOrDefault(transaction.productId, 0)
            totalTransactionsProductMap[transaction.productId] = currentSold + transaction.quantity
        }

        for (product in initialStock) {
            val initialStock = product.stock
            val totalTransactionsProduct = totalTransactionsProductMap.getOrDefault(product.id, 0)
            val remaining = initialStock - totalTransactionsProduct

            val currentStock = CurrentStock(
                id = product.id,
                name = product.productName,
                initialStock = initialStock,
                remainingStock = remaining,
                image = product.image
            )
            currentStocks.add(currentStock)
        }

        _state.update { it.copy(products = currentStocks) }
    }
}