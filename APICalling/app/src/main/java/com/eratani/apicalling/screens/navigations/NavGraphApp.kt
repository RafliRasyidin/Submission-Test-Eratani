package com.eratani.apicalling.screens.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.eratani.apicalling.data.local.Preferences
import com.eratani.apicalling.screens.register.RegisterScreen
import com.eratani.apicalling.screens.users.UserScreen

@Composable
fun NavGraphApp(
    navController: NavHostController,
    preferences: Preferences,
) {
    NavHost(
        navController = navController,
        startDestination = Navigations.Registrations
    ) {
        composable<Navigations.Registrations> {
            RegisterScreen(
                navController = navController,
                preferences = preferences
            )
        }
        composable<Navigations.Users> {
            UserScreen(
                navController = navController,
                preferences = preferences
            )
        }
    }
}