package com.example.chefconnect.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.chefconnect.ui.viewmodel.MealViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(viewModel: MealViewModel, onMealClick: (String) -> Unit) {
    val favoriteIds by viewModel.favoriteIds.collectAsState(initial = emptySet())

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Favoritos") })
        }
    ) { padding ->
        if (favoriteIds.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("No tienes favoritos aún")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(favoriteIds.toList()) { id ->
                    ListItem(
                        headlineContent = { Text(id) },
                        modifier = Modifier.clickable { onMealClick(id) },
                        trailingContent = {
                            IconButton(onClick = {
                                // Eliminar favorito
                                viewModel.toggleFavorite(com.example.chefconnect.data.model.Meal(id, "", ""))
                            }) {
                                Icon(Icons.Default.Delete, contentDescription = "Quitar")
                            }
                        }
                    )
                }
            }
        }
    }
}