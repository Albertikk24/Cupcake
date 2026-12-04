package com.example.lab7.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab7.navigation.Routes

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Главный экран", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
        Button(onClick = { onNavigate(Routes.Contacts.route) }) {
            Text("К контактам")
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { onNavigate(Routes.About.route) }) {
            Text("О приложении")
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { onNavigate(Routes.ListDetail.route) }) {
            Text("List-detail (адаптив)")
        }
    }
}