package com.eratani.inventoryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.eratani.inventoryapp.data.DataStock
import com.eratani.inventoryapp.data.JsonFileReader
import com.eratani.inventoryapp.data.StockProduct
import com.eratani.inventoryapp.screens.navigations.NavGraphApp
import com.eratani.inventoryapp.ui.theme.InventoryAppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private lateinit var jsonReader: JsonFileReader

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        jsonReader = JsonFileReader(this)
        prepopulateProductStock()
        enableEdgeToEdge()
        setContent {
            InventoryAppTheme {
                val navController = rememberNavController()
                NavGraphApp(navController)
            }
        }
    }

    private fun prepopulateProductStock() {
        lifecycleScope.launch {
            val data = jsonReader.read<List<StockProduct>>("stock.json")
            if (data != null) {
                DataStock.products = data.sortedBy { it.productName }
            }
        }
    }
}