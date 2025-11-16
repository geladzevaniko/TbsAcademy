package com.example.projecttemplate.presentation.screen.logged_user

import android.os.Bundle
import android.view.View
import androidx.activity.addCallback
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentLoginedUserBinding
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.presentation.view_model.LoggedViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel


class LoggedUserFragment : BaseFragment<FragmentLoginedUserBinding>(
    bindingInflater = FragmentLoginedUserBinding::inflate) {

    private val viewModel: LoggedViewModel by viewModel()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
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
            viewLifecycleOwner.lifecycleScope.launch {
                viewModel.clearToken()
                findNavController().navigate(R.id.action_loggedUserFragment_to_welcomeFragment)
            }
        }
    }
}