package com.freshguard.app.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.freshguard.app.data.database.FreshGuardDatabase
import com.freshguard.app.data.repository.IngredientRepository
import com.freshguard.app.databinding.FragmentSettingsBinding
import com.freshguard.app.util.PermissionHelper

/**
 * Settings Fragment
 * Manages app settings and configuration
 */
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SettingsViewModel by viewModels {
        val database = FreshGuardDatabase.getDatabase(requireContext())
        val repository = IngredientRepository(database.ingredientDao())
        SettingsViewModelFactory(repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.switchNotifications.isEnabled = false
        binding.switchCloudSync.isEnabled = false
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
