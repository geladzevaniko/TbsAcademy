package com.example.projecttemplate.presentation.screen.home

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.presentation.screen.home.adapter.UserItemAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch


@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(
    bindingInflater = FragmentHomeBinding::inflate) {

    private val viewModel: UsersViewModel by viewModels()
    private val adapter: UserItemAdapter by lazy { UserItemAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.loadUsers()
        bind()
    }

    override fun bind() {
        listeners()
        drawUsers()
        loader()
    }

    override fun listeners() {
        openProfilePage()
    }

    private fun openProfilePage(){
        binding.imgBtnProfile.setOnClickListener {
            findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToLoggedUserFragment())
        }
    }

    private fun drawUsers() = with(binding){
        usersRecycler.layoutManager = LinearLayoutManager(requireContext())
        usersRecycler.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.userList.collect { user ->
                adapter.submitList(user)
            }
        }
    }

    private fun loader(){
        collectFlow(viewModel.state){ state ->
            binding.loader.isVisible = state.loader
        }
    }
}