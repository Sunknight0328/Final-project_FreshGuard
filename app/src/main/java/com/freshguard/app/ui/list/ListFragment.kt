package com.freshguard.app.ui.list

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
import com.freshguard.app.databinding.FragmentListBinding
import com.freshguard.app.ui.adapter.IngredientAdapter

/**
 * List Fragment
 * Displays all ingredients, supports filtering and sorting
 */
class ListFragment : Fragment() {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: IngredientAdapter
    private val viewModel: ListViewModel by viewModels {
        val database = FreshGuardDatabase.getDatabase(requireContext())
        val repository = IngredientRepository(database.ingredientDao())
        ListViewModelFactory(repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeData()
    }

    private fun setupRecyclerView() {
        adapter = IngredientAdapter { ingredient ->
            // Click to delete
            viewModel.deleteIngredient(ingredient)
        }
        binding.rvIngredients.layoutManager = LinearLayoutManager(requireContext())
        binding.rvIngredients.adapter = adapter
    }

    private fun observeData() {
        viewModel.allIngredients.observe(viewLifecycleOwner, Observer { ingredients ->
            adapter.submitList(ingredients)
            binding.tvEmpty.visibility = if (ingredients.isEmpty()) View.VISIBLE else View.GONE
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
