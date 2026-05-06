package com.example.chefconnect.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chefconnect.data.repository.MealRepository
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class SearchViewModel : ViewModel() {
    private val repository = MealRepository()

    private val _searchState = MutableStateFlow<MealState>(MealState.Loading)
    val searchState: StateFlow<MealState> = _searchState.asStateFlow()

    private val _query = MutableStateFlow("")

    init {
        viewModelScope.launch {
            _query
                .debounce (500)  // 500ms de espera
                .filter { it.isNotBlank() }
                .collect { query ->
                    search(query)
                }
        }
    }

    fun onQueryChanged(newQuery: String) {
        _query.value = newQuery
    }

    private fun search(query: String) {
        viewModelScope.launch {
            _searchState.value = MealState.Loading
            try {
                val response = repository.searchMeals(query)
                val meals = response.meals ?: emptyList()
                _searchState.value = MealState.Success(meals)
            } catch (e: Exception) {
                _searchState.value = MealState.Error("Error en búsqueda: ${e.message}")
            }
        }
    }
}