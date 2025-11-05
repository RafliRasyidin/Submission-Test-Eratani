package com.eratani.inventoryapp.screens.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.eratani.inventoryapp.screens.stock.StockScreen
import com.eratani.inventoryapp.screens.transactions.TransactionsScreen

@Composable
fun NavGraphApp(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Navigations.Transactions
    ) {
        composable<Navigations.Transactions> {
            TransactionsScreen(navController)
        }

        composable<Navigations.Stock> {
            StockScreen(navController)
        }
    }
}