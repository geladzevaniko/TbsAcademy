package com.example.projecttemplate.presentation.screen.home

import android.widget.HorizontalScrollView
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.screen.home.adapter.StoryItemAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(bindingInflater = FragmentHomeBinding::inflate) {

    private val storyItemAdapter by lazy { StoryItemAdapter() }
    private val viewModel: HomeViewModel by viewModels()

    override fun bind() {
        viewModel.onEvent(HomeEvent.LoadLocations)
        setUpViewPager()
        observe()
    }

    private fun setUpViewPager() = with(binding){
        recyclerStory.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = storyItemAdapter
        }
    }

    override fun observe() {
        collectFlow(viewModel.state){state ->
            handleHomeState(state)
        }
    }

    private fun handleHomeState(state: HomeState) = with(binding){
        storyItemAdapter.submitList(state.locationList)
        loader.isVisible = state.isLoading
        state.error?.let {
            root.snackBar(state.error)
        }
    }
}