package com.example.projecttemplate.presentation.screen.new_habit

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentNewHabitBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import kotlinx.coroutines.launch
import okhttp3.internal.wait
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter


class NewHabitFragment : BaseFragment<FragmentNewHabitBinding>(
    bindingInflater = FragmentNewHabitBinding::inflate) {

    private val  viewModel: NewHabitViewModel by viewModels()

    override fun bind()  {
        test()
    }

    private fun test() = with(binding){
        tvStartDataDay.setOnClickListener {
            val now = LocalDate.now()

            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    viewModel.onStartDateSelected(
                        LocalDate.of(year, month + 1, day)
                    )
                },
                now.year,
                now.monthValue - 1,
                now.dayOfMonth
            ).show()
        }

        tvStartDataTime.setOnClickListener {
            val now = LocalTime.now()

            TimePickerDialog(
                requireContext(),
                { _, hour, minute ->
                    viewModel.onStartTimeSelected(
                        LocalTime.of(hour, minute)
                    )
                },
                now.hour,
                now.minute,
                true
            ).show()
        }


        viewLifecycleOwner.lifecycleScope.launch  {

            viewModel.startDate.collect { date ->
                tvStartDataDay.text = date?.format(
                    DateTimeFormatter.ofPattern("dd MMM yyyy")
                ) ?: "Start date"
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.startTime.collect { time ->
                tvStartDataTime.text = time?.format(
                    DateTimeFormatter.ofPattern("HH:mm")
                ) ?: "08:00"
            }
        }
    }
}



