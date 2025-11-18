package com.example.projecttemplate.presentation.screen.home

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.presentation.screen.home.adapter.UserItemAdapter
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class HomeFragment : BaseFragment<FragmentHomeBinding>(
    bindingInflater = FragmentHomeBinding::inflate) {

    private val viewModel: UsersViewModel by viewModel()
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
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.state.collect { state ->
                    handleLoader(state.loader)
                }
            }
        }
    }

    private fun handleLoader(visibility: Boolean){
        binding.loader.isVisible = visibility
    }
}