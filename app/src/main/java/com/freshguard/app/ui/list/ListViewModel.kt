package com.freshguard.app.ui.list

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.freshguard.app.data.model.Ingredient
import com.freshguard.app.data.repository.IngredientRepository
import kotlinx.coroutines.launch

/**
 * List page ViewModel
 * Manages ingredient list display and filtering
 */
class ListViewModel(private val repository: IngredientRepository) : ViewModel() {

    private var currentCategory: String? = null

    val allIngredients: LiveData<List<Ingredient>> = repository.getAllIngredients()

    /**
     * Filter ingredients by category
     */
    fun filterByCategory(category: String?): LiveData<List<Ingredient>> {
        currentCategory = category
        return if (category == null || category.isEmpty()) {
            repository.getAllIngredients()
        } else {
            repository.getIngredientsByCategory(category)
        }
    }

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
class ListViewModelFactory(private val repository: IngredientRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ListViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
