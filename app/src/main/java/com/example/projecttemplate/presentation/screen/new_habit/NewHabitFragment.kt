package com.example.projecttemplate.presentation.screen.new_habit

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentNewHabitBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.activeButton
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.currentLocalDate
import com.example.projecttemplate.presentation.extensions.currentLocalDateTime
import com.example.projecttemplate.presentation.extensions.currentLocalTime
import com.example.projecttemplate.presentation.extensions.etToString
import com.example.projecttemplate.presentation.extensions.getSelectedColor
import com.example.projecttemplate.presentation.extensions.inactiveButton
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.screen.new_habit.model.AddHabitModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.datetime.Clock
import java.util.UUID


@AndroidEntryPoint
class NewHabitFragment : BaseFragment<FragmentNewHabitBinding>(
    bindingInflater = FragmentNewHabitBinding::inflate) {

    private val  viewModel: NewHabitViewModel by viewModels()
    private var selectedFrequency = "DAILY"
    private var isProgrammaticChange = false

    override fun bind()  {
        listeners()
        observes()
    }

    override fun listeners() {
        setupFrequencyListeners()
        addHabit()
    }

    private fun addHabit(){
        binding.btnAddHabit.setOnClickListener {
            val newHabit = getNewHabit()
            viewModel.onEvent(NewHabitEvent.AddHabit(newHabit))
        }
    }

    override fun observes() {
        collectFlow(viewModel.sideEffect){ sideEffect ->
            handleSideEffect(sideEffect)
        }
    }

    private fun handleSideEffect(sideEffect: NewHabitSideEffect){
        when(sideEffect){
            NewHabitSideEffect.NavigateToHome ->
                findNavController().navigate(NewHabitFragmentDirections.actionNewHabitFragmentToHomeFragment())

            is NewHabitSideEffect.ShowErrorMessage ->
                binding.root.snackBar(getString(sideEffect.messageRes))
        }
    }

    private fun setupFrequencyListeners() = with(binding) {
        btnDaily.setOnClickListener {
            if (!isProgrammaticChange) {
                isProgrammaticChange = true

                btnDaily.activeButton()
                toggleDays.clearChecked()
                selectedFrequency = "DAILY"

                isProgrammaticChange = false
            }
            println(selectedFrequency)
        }

        toggleDays.addOnButtonCheckedListener { group, checkedId, isChecked ->
            if (!isProgrammaticChange) {
                isProgrammaticChange = true

                if (group.checkedButtonIds.isNotEmpty()) {
                    btnDaily.inactiveButton()
                    selectedFrequency = "CUSTOM"
                } else {
                    btnDaily.activeButton()
                    selectedFrequency = "DAILY"
                }

                isProgrammaticChange = false
            }
            println(selectedFrequency)
        }
    }

    private fun getNewHabit() : AddHabitModel = with(binding){
        AddHabitModel(
            id = UUID.randomUUID().toString(),
            userId = "",
            title = etHabitTitle.etToString(),
            description = etDescription.etToString(),
            color = radioGroup.getSelectedColor(),
            frequency = "DAILY",
            startDate = Clock.System.currentLocalDate(),
            startTime = Clock.System.currentLocalTime(),
            isActive = false,
            createdAt = Clock.System.currentLocalDateTime().toString(),
        )
    }
}



