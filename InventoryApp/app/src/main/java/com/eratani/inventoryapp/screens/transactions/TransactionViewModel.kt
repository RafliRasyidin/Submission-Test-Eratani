package com.eratani.inventoryapp.screens.transactions

import androidx.lifecycle.ViewModel
import com.eratani.inventoryapp.data.CurrentStock
import com.eratani.inventoryapp.data.DataStock
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TransactionViewModel : ViewModel() {

    private val _state = MutableStateFlow(TransactionState())
    val state = _state.asStateFlow()

    fun getProducts() {
        val products = DataStock.products
        val transactions = DataStock.transactions
        val currentStocks = mutableListOf<CurrentStock>()

        val totalTransactionsProductMap = mutableMapOf<Int, Int>()
        for (transaction in transactions) {
            val currentSold = totalTransactionsProductMap.getOrDefault(transaction.productId, 0)
            totalTransactionsProductMap[transaction.productId] = currentSold + transaction.quantity
        }

        for (product in products) {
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
        _state.update {
            it.copy(
                transactions = currentStocks,
                enabledSaveButton = false
            )
        }
    }

    fun updateQuantityProduct(productId: Int, quantity: Int) {
        _state.update {
            it.copy(
                transactions = it.transactions.map { item ->
                    if (item.id == productId) {
                        item.copy(quantity = quantity)
                    } else item
                },
            )
        }
        _state.update {
            it.copy(
                enabledSaveButton = it.transactions.any { item -> item.quantity > 0}
            )
        }
    }

    fun save() {
        val addedTransactionsProduct = state.value.transactions.filter { it.quantity > 0 }.map { it.toTransactionProduct() }
        val transactions = DataStock.transactions
        transactions.addAll(addedTransactionsProduct)

        getProducts()
    }
}