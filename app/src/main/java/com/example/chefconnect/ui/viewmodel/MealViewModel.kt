package com.example.chefconnect.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.chefconnect.data.model.Meal
import com.example.chefconnect.data.network.Category
import com.example.chefconnect.data.repository.MealRepository
import com.example.chefconnect.util.NotificationHelper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

sealed class MealState {
    object Loading : MealState()
    data class Success(val meals: List<Meal>) : MealState()
    data class Error(val message: String) : MealState()
}

sealed class CategoryState {
    object Loading : CategoryState()
    data class Success(val categories: List<Category>) : CategoryState()
    data class Error(val message: String) : CategoryState()
}

class MealViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = MealRepository()
    private val notificationHelper = NotificationHelper(application)

    private val _mealState = MutableStateFlow<MealState>(MealState.Loading)
    val mealState: StateFlow<MealState> = _mealState.asStateFlow()

    private val _categoryState = MutableStateFlow<CategoryState>(CategoryState.Loading)
    val categoryState: StateFlow<CategoryState> = _categoryState.asStateFlow()

    private val favoritesStore = application.getSharedPreferences("favorites", 0)
    val favoriteIds: Flow<Set<String>> = flow {
        val set = favoritesStore.getStringSet("ids", emptySet()) ?: emptySet()
        emit(set)
    }

    init {
        loadCategories()
    }

    fun loadCategories() {
        viewModelScope.launch {
            _categoryState.value = CategoryState.Loading
            try {
                val response = repository.getCategories()
                _categoryState.value = CategoryState.Success(response.categories)
            } catch (e: Exception) {
                _categoryState.value = CategoryState.Error("Error al cargar categorías: ${e.message}")
            }
        }
    }

    fun loadMealsByCategory(category: String) {
        viewModelScope.launch {
            _mealState.value = MealState.Loading
            try {
                val response = repository.getMealsByCategory(category)
                val meals = response.meals ?: emptyList()
                _mealState.value = MealState.Success(meals)
            } catch (e: Exception) {
                _mealState.value = MealState.Error("Error: ${e.message}")
            }
        }
    }

    fun toggleFavorite(meal: Meal) {
        viewModelScope.launch {
            val prefs = favoritesStore
            val currentSet = prefs.getStringSet("ids", emptySet())?.toMutableSet() ?: mutableSetOf()
            val isFavorite = currentSet.contains(meal.idMeal)
            if (isFavorite) {
                currentSet.remove(meal.idMeal)
            } else {
                currentSet.add(meal.idMeal)
                notificationHelper.triggerNotification(
                title = "Añadido a favoritos",
                message = "${meal.strMeal} ahora está en tus favoritos",
                mealId = meal.idMeal
                )
            }
            prefs.edit().putStringSet("ids", currentSet).apply()
        }
    }

    fun isFavorite(mealId: String): Flow<Boolean> = favoriteIds.map { it.contains(mealId) }
}