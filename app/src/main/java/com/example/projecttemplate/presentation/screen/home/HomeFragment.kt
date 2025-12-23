package com.example.projecttemplate.presentation.screen.home


import android.widget.LinearLayout
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extension.collectFlow
import com.example.projecttemplate.presentation.screen.home.adapter.UpcomingEventsAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(
    bindingInflater = FragmentHomeBinding::inflate) {

    private val viewModel : HomeViewModel by viewModels()
    private val upcomingEventsAdapter: UpcomingEventsAdapter by lazy { UpcomingEventsAdapter() }


    override fun bind() {
        listeners()
        observes()
        loadEvents()
    }

    override fun listeners() {

    }

    override fun observes() {
        collectFlow(viewModel.state){state ->
            handleState(state)
        }
    }

    private fun handleState(state: HomeState){
        setUpUpcomingEventAdapter(state)
    }

    private fun setUpUpcomingEventAdapter(state: HomeState){
        binding.recyclerEvents.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = upcomingEventsAdapter
        }
        upcomingEventsAdapter.submitList(state.eventList)
    }

    private fun loadEvents(){
        viewModel.onEvent(HomeEvent.LoadEvents)
    }

}