package com.example.projecttemplate.presentation.screen.logged_user

import android.os.Bundle
import android.view.View
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.data.repository.AuthRepository
import com.example.projecttemplate.databinding.FragmentLoginedUserBinding
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.presentation.view_model.AuthViewModel
import com.example.projecttemplate.presentation.view_model.AuthViewModelFactory


class LoggedUserFragment : BaseFragment<FragmentLoginedUserBinding>(
    bindingInflater = FragmentLoginedUserBinding::inflate) {

    private lateinit var viewModel: AuthViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val repository = AuthRepository(requireContext())
        val factory = AuthViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[AuthViewModel::class.java]
        bind()
    }

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        logout()
    }

    private fun logout(){
        binding.btnLogOut.setOnClickListener {
            viewModel.clearToken()
            findNavController().navigate(R.id.action_loggedUserFragment_to_welcomeFragment)
        }
    }
}