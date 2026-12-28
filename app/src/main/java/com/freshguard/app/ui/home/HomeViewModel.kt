package com.freshguard.app.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.freshguard.app.data.model.Ingredient
import com.freshguard.app.data.repository.IngredientRepository
import kotlinx.coroutines.launch

/**
 * Home ViewModel
 * Manages home page data state and business logic
 */
class HomeViewModel(private val repository: IngredientRepository) : ViewModel() {

    val allIngredients: LiveData<List<Ingredient>> = repository.getAllIngredients()
    val expiringSoonIngredients: LiveData<List<Ingredient>> = repository.getExpiringSoonIngredients()
    val totalCount: LiveData<Int> = repository.getTotalCount()

    /**
     * Delete ingredient
     */
    fun deleteIngredient(ingredient: Ingredient) {
        viewModelScope.launch {
            repository.deleteIngredient(ingredient)
        }
    }
}

/**
 * ViewModel Factory
 */
class HomeViewModelFactory(private val repository: IngredientRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
