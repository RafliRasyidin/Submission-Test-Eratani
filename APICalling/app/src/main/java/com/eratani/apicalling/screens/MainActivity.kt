package com.eratani.apicalling.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.navigation.compose.rememberNavController
import com.eratani.apicalling.data.local.AppPreferences
import com.eratani.apicalling.screens.navigations.NavGraphApp
import com.eratani.apicalling.ui.theme.APICallingTheme

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {

    private val preferences: AppPreferences by lazy { AppPreferences(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APICallingTheme {
                val navController = rememberNavController()
                NavGraphApp(
                    navController = navController,
                    preferences = preferences
                )
            }
        }
    }
}

