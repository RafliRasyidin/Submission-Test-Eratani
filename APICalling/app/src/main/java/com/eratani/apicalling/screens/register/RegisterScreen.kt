package com.eratani.apicalling.screens.register

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Female
import androidx.compose.material.icons.filled.Male
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.eratani.apicalling.data.local.Preferences
import com.eratani.apicalling.screens.component.TextFieldApp
import com.eratani.apicalling.screens.navigations.Navigations
import kotlinx.coroutines.launch

@Composable
fun RegisterScreen(
    navController: NavHostController,
    preferences: Preferences,
    modifier: Modifier = Modifier,
    viewModel: RegisterViewModel = viewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val genders = listOf("Male", "Female")
    var selectedGenderIndex by remember { mutableIntStateOf(0) }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    LaunchedEffect(Unit) {
        if (preferences.isLogin()) {
            navController.navigate(Navigations.Users) {
                popUpTo(Navigations.Registrations) {
                    inclusive = true
                }
            }
        }
    }

    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess) {
            scope.launch {
                preferences.login()
                Toast.makeText(context, "Success Register", Toast.LENGTH_SHORT).show()
                navController.navigate(Navigations.Users)
            }
        }
    }

    LaunchedEffect(state.isFailed) {
        if (state.isFailed) {
            Toast.makeText(context, state.errorMessage, Toast.LENGTH_LONG).show()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { insetPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(insetPadding)
                    .padding(16.dp)
            ) {
                Spacer(Modifier.weight(0.3F))
                Text(
                    text = "Register",
                    style = MaterialTheme.typography.displayMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(16.dp))
                TextFieldApp(
                    label = "Username",
                    value = state.username,
                    onValueChange = { newText ->
                        viewModel.setUsername(newText)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    hint = "Enter your username"
                )
                Spacer(Modifier.height(16.dp))
                TextFieldApp(
                    label = "Email",
                    value = state.email,
                    onValueChange = { newText ->
                        viewModel.setEmail(newText)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    hint = "Enter your email",
                    keyboardType = KeyboardType.Email
                )
                Spacer(Modifier.height(16.dp))
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    genders.forEachIndexed { index, label ->
                        SegmentedButton(
                            shape = SegmentedButtonDefaults.itemShape(
                                index = index,
                                count = genders.size
                            ),
                            onClick = {
                                selectedGenderIndex = index
                                viewModel.setGender(selectedGenderIndex)
                            },
                            selected = index == selectedGenderIndex,
                            label = {
                                Text(label)
                            },
                            icon = {
                                Icon(
                                    imageVector = when (index) {
                                        0 -> Icons.Default.Male
                                        else -> Icons.Default.Female
                                    },
                                    contentDescription = null
                                )
                            }
                        )
                    }
                }
                Spacer(Modifier.height(36.dp))
                Button(
                    onClick = {
                        viewModel.register()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = state.username.isNotEmpty() && state.email.isNotEmpty() && !state.isLoading
                ) {
                    Text(text = "Sign Up")
                }
                Spacer(Modifier.weight(1F))
            }
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
        }
    }
}