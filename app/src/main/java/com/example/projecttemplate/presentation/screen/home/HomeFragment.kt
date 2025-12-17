package com.example.projecttemplate.presentation.screen.home


import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.screen.home.adpter.HabitItemAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(
    bindingInflater = FragmentHomeBinding::inflate) {

    private val viewModel : HomeViewModel by viewModels()
    private val habitAdapter : HabitItemAdapter by lazy { HabitItemAdapter() }

    override fun bind() {
        binding.btnAddHabit.setOnClickListener {
            findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToNewHabitFragment())
        }
        viewModel.onEvent(HomeEvent.LoadInformation)
        observes()
        listeners()
    }

    override fun listeners() {
        logout()
        updateHabitStatus()
        deleteHabit()
    }

    override fun observes() {
        handleState()
        setUpHabitAdapter()
        handleSideEffects()
    }

    private fun handleState(){
        collectFlow(viewModel.state){ state ->
            binding.loader.isVisible = state.loader
            habitAdapter.submitList(state.habitList)
            setUpHomePage(state)
        }
    }

    private fun updateHabitStatus(){
        habitAdapter.onClick = { habit ->
            val updatedHabit = habit.copy(isActive = !habit.isActive)
            viewModel.onEvent(HomeEvent.CheckHabitAsDone(updatedHabit))
        }
    }

    private fun deleteHabit(){
        habitAdapter.longPress = { habit ->
            viewModel.onEvent(HomeEvent.DeleteHabit(habit.id))
        }
    }

    private fun handleSideEffects(){
        collectFlow(viewModel.sideEffect){ sideEffect ->
            when(sideEffect){
                HomeSideEffect.NavigateToLogin ->
                    findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToLoginFragment())
            }
        }
    }

    private fun setUpHabitAdapter(){
        binding.recyclerHabit.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = habitAdapter
        }
    }

    private fun setUpHomePage(state: HomeState) = with(binding){
        val user = state.user!!
        tvWelcome.text =
            getString(R.string.hi)
                .plus(" ")
                .plus(user.firstName)

        btnProfile.text = user.firstName?.first()?.uppercase()
    }

    private fun logout(){
        binding.btnProfile.setOnClickListener {
            viewModel.onEvent(HomeEvent.Logout)
        }
    }
}