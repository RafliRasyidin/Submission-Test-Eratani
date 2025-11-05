@file:OptIn(ExperimentalMaterial3Api::class)

package com.eratani.apicalling.screens.users

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.eratani.apicalling.data.local.Preferences
import com.eratani.apicalling.data.remote.UsersResponse
import com.eratani.apicalling.screens.navigations.Navigations
import kotlinx.coroutines.launch

@Composable
fun UserScreen(
    navController: NavHostController,
    preferences: Preferences,
    modifier: Modifier = Modifier,
    viewModel: UsersViewModel = viewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var showDialogLogout by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                modifier = Modifier.padding(horizontal = 16.dp),
                title = {
                    Text(
                        text = "Users",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                actions = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Logout,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .clickable {
                                showDialogLogout = true
                            }
                    )
                }
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp)
        ) {
            UserTable(state.users)
        }

        if (showDialogLogout) {
            Dialog(
                onDismissRequest = {
                    showDialogLogout = false
                }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Logout",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = "Are you sure you want to logout?",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Cancel",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.clickable {
                                showDialogLogout = false
                            }
                        )
                        Spacer(Modifier.width(16.dp))
                        Button(
                            onClick = {
                                scope.launch {
                                    preferences.logout()
                                    showDialogLogout = false
                                    navController.navigate(Navigations.Registrations) {
                                        popUpTo(Navigations.Users) {
                                            inclusive = true
                                        }
                                    }
                                }
                            },
                            content = {
                                Text(
                                    text = "Yes",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun UserTable(
    users: List<UsersResponse>
) {
    val columnNameWeight = 1f   // Name
    val columnEmailWeight = 1.5f // Email (give more space)
    val columnGenderWeight = 0.8f // Gender

    LazyColumn(modifier = Modifier.fillMaxWidth()) {
        // 1. The Header Row
        stickyHeader {
            Row(
                Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh) // Optional: background for header
                    .padding(16.dp)
            ) {
                Text(
                    text = "Name",
                    modifier = Modifier.weight(columnNameWeight),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Email",
                    modifier = Modifier.weight(columnEmailWeight),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Gender",
                    modifier = Modifier.weight(columnGenderWeight),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
            HorizontalDivider()
        }
        items(users) { user ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = user.name,
                    modifier = Modifier.weight(columnNameWeight)
                )
                Text(
                    text = user.email,
                    modifier = Modifier.weight(columnEmailWeight)
                )
                Text(
                    text = user.gender,
                    modifier = Modifier.weight(columnGenderWeight)
                )
            }
            HorizontalDivider()
        }
    }
}