package com.example.chefconnect.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.chefconnect.data.model.Meal
import com.example.chefconnect.data.repository.MealRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = MealRepository()
    private val favoritesStore = application.getSharedPreferences("favorites", 0)

    fun getFavoriteMeals(): Flow<List<Meal>> = flow {
        val ids = favoritesStore.getStringSet("ids", emptySet()) ?: emptySet()
        emit(emptyList()) // Placeholder
    }
}