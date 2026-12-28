package com.freshguard.app.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.freshguard.app.data.repository.IngredientRepository
import kotlinx.coroutines.launch

/**
 * Settings page ViewModel
 * Manages app settings and configuration
 */
class SettingsViewModel(private val repository: IngredientRepository) : ViewModel() {

    /**
     * Sync with cloud data
     */
    fun syncWithCloud() {
        viewModelScope.launch {
            // TODO: Implement cloud sync
            repository.syncFromFirestore()
        }
    }
}

/**
 * ViewModel Factory
 */
class SettingsViewModelFactory(private val repository: IngredientRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SettingsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SettingsViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
