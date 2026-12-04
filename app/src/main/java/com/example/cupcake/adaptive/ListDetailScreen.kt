package com.example.cupcake.adaptive

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowWidthSizeClass

@Composable
fun ListDetailScreen() {
    val items = remember { (1..20).map { "Элемент $it" } }
    var selected by remember { mutableStateOf<String?>(null) }

    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
    val isCompact = windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.COMPACT

    if (isCompact) {
        if (selected == null) {
            LazyColumn(Modifier.fillMaxSize()) {
                items(items) { item ->
                    ListItem(
                        headlineContent = { Text(item) },
                        modifier = Modifier.clickable { selected = item }
                    )
                    HorizontalDivider()
                }
            }
        } else {
            BackHandler { selected = null }
            DetailPane(item = selected!!, onBack = { selected = null })
        }
    } else {
        Row(Modifier.fillMaxSize()) {
            LazyColumn(Modifier.weight(1f)) {
                items(items) { item ->
                    ListItem(
                        headlineContent = { Text(item) },
                        modifier = Modifier
                            .clickable { selected = item }
                            .background(
                                if (selected == item)
                                    MaterialTheme.colorScheme.secondaryContainer
                                else Color.Transparent
                            )
                    )
                    HorizontalDivider()
                }
            }
            VerticalDivider()
            DetailPane(
                item = selected ?: "Выберите элемент",
                onBack = null,
                modifier = Modifier.weight(1.5f)
            )
        }
    }
}

@Composable
private fun DetailPane(item: String, onBack: (() -> Unit)?, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (onBack != null) {
            TextButton(onClick = onBack) { Text("← Назад") }
        }
        Text(item, style = MaterialTheme.typography.headlineMedium)
        Text("Подробное описание для «$item». Здесь может быть любой контент.")
    }
}