package com.example.chefconnect.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.chefconnect.ui.viewmodel.MealState
import com.example.chefconnect.ui.viewmodel.MealViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealGridScreen(
    category: String,
    viewModel: MealViewModel,
    onMealClick: (String) -> Unit
) {
    LaunchedEffect(category) {
        viewModel.loadMealsByCategory(category)
    }
    val mealState by viewModel.mealState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(category) })
        }
    ) { padding ->
        when (val state = mealState) {
            is MealState.Loading -> {
                Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is MealState.Success -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    modifier = Modifier.padding(padding)
                ) {
                    items(state.meals.size) { index ->
                        MealCard(meal = state.meals[index]) {
                            onMealClick(state.meals[index].idMeal)
                        }
                    }
                }
            }
            is MealState.Error -> {
                Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                    Text(text = state.message, color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}