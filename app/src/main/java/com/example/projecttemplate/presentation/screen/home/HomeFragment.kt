package com.example.projecttemplate.presentation.screen.home

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.paging.CombinedLoadStates
import androidx.paging.LoadState
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.extensions.hide
import com.example.projecttemplate.presentation.extensions.show
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.extensions.toUserFriendlyMessage
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.presentation.screen.home.adapter.PagingUsersAdapter
import com.example.projecttemplate.presentation.screen.home.adapter.PagingUsersLoadStateAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch


@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(
    bindingInflater = FragmentHomeBinding::inflate) {

    private val viewModel: HomeViewModel by viewModels()
    private val adapter: PagingUsersAdapter by lazy { PagingUsersAdapter() }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        listeners()
        drawUsers()
        handleLoader()
    }

    override fun listeners() {
        openProfilePage()
        openAddUserPage()
    }

    private fun openProfilePage(){
        binding.imgBtnProfile.setOnClickListener {
            findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToLoggedUserFragment())
        }
    }

    private fun openAddUserPage(){
        binding.imgBtnAddUser.setOnClickListener {
            findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToAddUserFragment())
        }
    }

    private fun drawUsers() = with(binding) {
        usersRecycler.layoutManager = LinearLayoutManager(requireContext())
        usersRecycler.adapter = adapter.withLoadStateFooter(
            footer = PagingUsersLoadStateAdapter{
                adapter.retry()
            }
        )

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.users.collectLatest { pagingData ->
                adapter.submitData(pagingData)
            }
        }
    }


    private fun handleLoader() = with(binding){
        viewLifecycleOwner.lifecycleScope.launch {
            adapter.loadStateFlow.collectLatest { loadState ->
                loader.isVisible = loadState.refresh is LoadState.Loading
                handlePagingState(loadState)
            }
        }
    }

    private fun handlePagingState(loadState: CombinedLoadStates) = with(binding) {
        val refreshState = loadState.refresh

        if (refreshState is LoadState.Error) {
            val errorMsg = refreshState.error.toUserFriendlyMessage(requireContext())
            root.snackBar(errorMsg)
            btnRetry.show()

            btnRetry.setOnClickListener {
                adapter.refresh()
            }
        } else {
            btnRetry.hide()
        }
    }

}