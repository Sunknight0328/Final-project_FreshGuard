package com.freshguard.app.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.freshguard.app.data.model.Ingredient
import com.freshguard.app.databinding.ItemIngredientBinding
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Ingredient list adapter
 * Uses ListAdapter for efficient list updates
 */
class IngredientAdapter(
    private val onItemClick: (Ingredient) -> Unit
) : ListAdapter<Ingredient, IngredientAdapter.IngredientViewHolder>(IngredientDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IngredientViewHolder {
        val binding = ItemIngredientBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return IngredientViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IngredientViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class IngredientViewHolder(
        private val binding: ItemIngredientBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        fun bind(ingredient: Ingredient) {
            binding.tvName.text = ingredient.name
            binding.tvCategory.text = ingredient.category
            binding.tvExpiryDate.text = dateFormat.format(ingredient.expiryDate)

            // Set color based on expiry status
            binding.tvExpiryDate.setTextColor(binding.root.context.getColor(com.freshguard.app.R.color.text_secondary))
            when {
                ingredient.isExpired() -> {
                    binding.tvExpiryDate.setTextColor(
                        binding.root.context.getColor(com.freshguard.app.R.color.expired)
                    )
                }
                ingredient.isExpiringSoon() -> {
                    binding.tvExpiryDate.setTextColor(
                        binding.root.context.getColor(com.freshguard.app.R.color.expiring_soon)
                    )
                }
            }

            binding.root.setOnClickListener {
                androidx.appcompat.app.AlertDialog.Builder(it.context)
                    .setTitle("Remove this ingredient?")
                    .setMessage(ingredient.name)
                    .setNegativeButton(android.R.string.cancel, null)
                    .setPositiveButton("Remove") { _, _ -> onItemClick(ingredient) }
                    .show()
            }
        }
    }

    private class IngredientDiffCallback : DiffUtil.ItemCallback<Ingredient>() {
        override fun areItemsTheSame(oldItem: Ingredient, newItem: Ingredient): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Ingredient, newItem: Ingredient): Boolean {
            return oldItem == newItem
        }
    }
}
