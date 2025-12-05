package com.example.projecttemplate.presentation.screen

import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.screen.adapter.UsersItemAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(bindingInflater = FragmentHomeBinding::inflate) {

    private val viewModel : HomeViewModel by viewModels()
    private val usersAdapter : UsersItemAdapter by lazy { UsersItemAdapter() }

    override fun bind() {
        viewModel.onEvent(HomeEvent.GetUsers)
        setUpUsersRecycler()
        observe()
        listeners()
    }

    override fun listeners() {
        deleteUsers()
    }

    override fun observe() = with(binding){
        collectFlow(viewModel.networkState) { networkState ->
            handleActivityStatus(networkState.isOnline)
        }

        collectFlow(viewModel.state){ state ->
            state.error?.let {
                root.snackBar(state.error)
                loader.isVisible = state.isLoading
            }
        }
    }

    private fun handleActivityStatus(netWorkStatus: Boolean) = with(binding){
        if (netWorkStatus){
            tvActivityStatus.text = getString(R.string.you_are_online)
            circleActivityStatus.setBackgroundResource(R.drawable.status_circle_online)
        }else{
            tvActivityStatus.text = getString(R.string.you_are_offline)
            circleActivityStatus.setBackgroundResource(R.drawable.status_circle_offline)
        }
    }

    private fun deleteUsers(){
        binding.btnDeleteUsers.setOnClickListener {
            viewModel.onEvent(HomeEvent.DeleteUsers)
        }
    }

    private fun setUpUsersRecycler() = with(binding){
        usersRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = usersAdapter
        }

        collectFlow(viewModel.state){ state ->
            usersAdapter.submitList(state.users)
        }
    }

}