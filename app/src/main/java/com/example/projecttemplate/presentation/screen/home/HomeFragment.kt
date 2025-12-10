package com.example.projecttemplate.presentation.screen.home

import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.screen.home.adapter.PostItemAdapter
import com.example.projecttemplate.presentation.screen.home.adapter.StoryItemAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(bindingInflater = FragmentHomeBinding::inflate) {

    private val storyItemAdapter by lazy { StoryItemAdapter() }
    private val postItemAdapter by lazy { PostItemAdapter() }
    private val viewModel: HomeViewModel by viewModels()

    override fun bind() {
        viewModel.onEvent(HomeEvent.LoadStory)
        viewModel.onEvent(HomeEvent.LoadPost)
        observe()
        setUpStoryRecycler()
        setUpPostRecycler()
    }

    override fun observe() {
        collectFlow(viewModel.state){state ->
            handleHomeState(state)
        }
    }

    private fun setUpStoryRecycler() = with(binding){
        recyclerStory.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = storyItemAdapter
        }
    }

    private fun setUpPostRecycler() = with(binding){
        recyclerPost.apply {
            layoutManager = LinearLayoutManager(requireContext(),)
            adapter = postItemAdapter
        }
    }


    private fun handleHomeState(state: HomeState) = with(binding){
        storyItemAdapter.submitList(state.storyList)
        postItemAdapter.submitList(state.postList)
        loader.isVisible = state.isLoading
        state.error?.let {
            root.snackBar(state.error)
        }

        println("### ${state.postList}")
    }

}