package com.example.chefconnect.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.chefconnect.data.model.Meal
import com.example.chefconnect.ui.viewmodel.MealState
import com.example.chefconnect.ui.viewmodel.MealViewModel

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

@Composable
fun (() -> Unit).MealCard(meal: Meal) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .clickable { this() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            AsyncImage(
                model = meal.strMealThumb,
                contentDescription = meal.strMeal,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = meal.strMeal,
                modifier = Modifier.padding(8.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleSmall
            )
        }
    }
}