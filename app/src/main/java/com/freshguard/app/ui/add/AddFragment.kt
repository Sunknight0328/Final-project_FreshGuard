package com.freshguard.app.ui.add

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.freshguard.app.data.database.FreshGuardDatabase
import com.freshguard.app.data.repository.IngredientRepository
import com.freshguard.app.databinding.FragmentAddBinding
import com.freshguard.app.util.PermissionHelper
import java.util.Calendar

/**
 * Add ingredient Fragment
 * Supports manual input and receipt scanning (reserved OCR interface)
 */
class AddFragment : Fragment() {

    private var _binding: FragmentAddBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AddViewModel by viewModels {
        val database = FreshGuardDatabase.getDatabase(requireContext())
        val repository = IngredientRepository(database.ingredientDao())
        AddViewModelFactory(repository)
    }

    private var selectedDate: Long? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Select date
        binding.btnSelectDate.setOnClickListener {
            showDatePicker()
        }

        binding.btnScanReceipt.isEnabled = false

        // Save
        binding.btnSave.setOnClickListener {
            saveIngredient()
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDay ->
                val selectedCalendar = Calendar.getInstance()
                selectedCalendar.set(selectedYear, selectedMonth, selectedDay)
                selectedCalendar.set(Calendar.HOUR_OF_DAY, 23)
                selectedCalendar.set(Calendar.MINUTE, 59)
                selectedCalendar.set(Calendar.SECOND, 59)
                selectedCalendar.set(Calendar.MILLISECOND, 999)
                selectedDate = selectedCalendar.timeInMillis
                binding.tvSelectedDate.text = "${selectedYear}-${selectedMonth + 1}-${selectedDay}"
            },
            year, month, day
        ).show()
    }

    private fun saveIngredient() {
        val name = binding.etName.text.toString().trim()
        val category = binding.etCategory.text.toString().trim()

        if (name.isEmpty()) {
            Toast.makeText(requireContext(), "Please enter ingredient name", Toast.LENGTH_SHORT).show()
            return
        }

        if (selectedDate == null) {
            Toast.makeText(requireContext(), "Please select expiry date", Toast.LENGTH_SHORT).show()
            return
        }

        viewModel.saveIngredient(name, category, selectedDate!!)
        Toast.makeText(requireContext(), "Saved successfully", Toast.LENGTH_SHORT).show()

        // Clear input
        binding.etName.text?.clear()
        binding.etCategory.text?.clear()
        binding.tvSelectedDate.text = getString(com.freshguard.app.R.string.add_date_not_selected)
        selectedDate = null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
