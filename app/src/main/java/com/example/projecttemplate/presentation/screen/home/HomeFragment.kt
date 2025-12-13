package com.example.projecttemplate.presentation.screen.home


import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.common.BaseFragment


class HomeFragment : BaseFragment<FragmentHomeBinding>(
    bindingInflater = FragmentHomeBinding::inflate) {


    override fun bind() {
        binding.btnAddHabit.setOnClickListener {
            findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToNewHabitFragment())
        }
    }
}