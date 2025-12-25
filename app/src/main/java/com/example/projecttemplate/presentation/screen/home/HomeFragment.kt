package com.example.projecttemplate.presentation.screen.home


import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extension.collectFlow
import com.example.projecttemplate.presentation.extension.snackBar
import com.example.projecttemplate.presentation.screen.home.adapter.CategoryAdapter
import com.example.projecttemplate.presentation.screen.home.adapter.TrendingEventsAdapter
import com.example.projecttemplate.presentation.screen.home.adapter.UpcomingEventsAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(
    bindingInflater = FragmentHomeBinding::inflate) {

    private val viewModel : HomeViewModel by viewModels()
    private val upcomingEventsAdapter: UpcomingEventsAdapter by lazy { UpcomingEventsAdapter() }
    private val categoryAdapter: CategoryAdapter by lazy { CategoryAdapter() }
    private val trendingEventsAdapter: TrendingEventsAdapter by lazy { TrendingEventsAdapter() }

    override fun bind() {
        listeners()
        observes()
        loadEvents()
    }

    override fun listeners() {
        navigateToDetailsPage()
    }

    override fun observes() {
        collectFlow(viewModel.state){state ->
            handleState(state)
        }
    }

    private fun handleState(state: HomeState){
        setUpUpcomingEventAdapter(state)
        setUpCategoryAdapter(state)
        setUpTrendingEventAdapter(state)
        binding.loader.isVisible = state.isLoading
        state.error?.let {
            binding.root.snackBar(state.error)
        }
    }

    private fun setUpUpcomingEventAdapter(state: HomeState){
        binding.recyclerEvents.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = upcomingEventsAdapter
        }
        upcomingEventsAdapter.submitList(state.eventList)
    }

    private fun setUpCategoryAdapter(state: HomeState){
        binding.recyclerCategory.apply {
            layoutManager = GridLayoutManager(
                requireContext(),
                3,
                GridLayoutManager.VERTICAL,
                false
            )
            adapter = categoryAdapter
        }
        categoryAdapter.submitList(state.categoryList)
    }

    private fun setUpTrendingEventAdapter(state: HomeState){
        binding.recyclerTrendingEvent.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = trendingEventsAdapter
        }
        trendingEventsAdapter.submitList(state.eventList)
    }

    private fun navigateToDetailsPage(){
        upcomingEventsAdapter.onClick = { eventId ->
            findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToEventDetailFragment(eventId))
        }
    }
    
    private fun loadEvents(){
        viewModel.onEvent(HomeEvent.LoadEvents)
    }

}