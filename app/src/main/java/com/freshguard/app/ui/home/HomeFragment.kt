package com.freshguard.app.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.freshguard.app.data.database.FreshGuardDatabase
import com.freshguard.app.data.repository.IngredientRepository
import com.freshguard.app.databinding.FragmentHomeBinding
import com.freshguard.app.ui.adapter.IngredientAdapter

/**
 * Home Fragment
 * Displays expiring ingredients and overview information
 */
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: IngredientAdapter
    private val viewModel: HomeViewModel by viewModels {
        val database = FreshGuardDatabase.getDatabase(requireContext())
        val repository = IngredientRepository(database.ingredientDao())
        HomeViewModelFactory(repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeData()
    }

    private fun setupRecyclerView() {
        adapter = IngredientAdapter { ingredient ->
            // Click to delete (can be extended to detail page)
            viewModel.deleteIngredient(ingredient)
        }
        binding.rvIngredients.layoutManager = LinearLayoutManager(requireContext())
        binding.rvIngredients.adapter = adapter
    }

    private fun observeData() {
        // Observe expiring ingredients
        viewModel.expiringSoonIngredients.observe(viewLifecycleOwner, Observer { ingredients ->
            adapter.submitList(ingredients)
            binding.tvEmpty.visibility = if (ingredients.isEmpty()) View.VISIBLE else View.GONE
        })

        // Observe total count
        viewModel.totalCount.observe(viewLifecycleOwner, Observer { count ->
            binding.tvTotalCount.text = getString(com.freshguard.app.R.string.home_total_count, count)
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
