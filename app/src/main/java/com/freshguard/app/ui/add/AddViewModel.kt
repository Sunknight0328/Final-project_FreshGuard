package com.freshguard.app.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.freshguard.app.data.model.Ingredient
import com.freshguard.app.data.repository.IngredientRepository
import kotlinx.coroutines.launch

/**
 * Add page ViewModel
 * Manages business logic for adding ingredients
 */
class AddViewModel(private val repository: IngredientRepository) : ViewModel() {

    /**
     * Save ingredient
     */
    fun saveIngredient(
        name: String,
        category: String,
        expiryDate: Long
    ) {
        viewModelScope.launch {
            val ingredient = Ingredient(
                name = name,
                category = category,
                expiryDate = expiryDate
            )
            repository.insertIngredient(ingredient)
        }
    }

    /**
     * Reserved: Add ingredients from OCR results
     */
    fun addIngredientsFromOCR(ocrResults: List<String>) {
        viewModelScope.launch {
            // TODO: Implement OCR result parsing and batch adding
            // val ingredients = parseOCRResults(ocrResults)
            // ingredients.forEach { repository.insertIngredient(it) }
        }
    }
}

/**
 * ViewModel Factory
 */
class AddViewModelFactory(private val repository: IngredientRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AddViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
