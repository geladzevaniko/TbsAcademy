package com.example.projecttemplate.presentation.screen.logged_user

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentLoginedUserBinding
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LoggedUserFragment : BaseFragment<FragmentLoginedUserBinding>(
    bindingInflater = FragmentLoginedUserBinding::inflate) {

    private val viewModel: LoggedViewModel by viewModels()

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
                viewModel.onEvent(LoggedEvent.LogOut)
            }
        }

        collectFlow(viewModel.sideEffect){ sideEffect ->
            when(sideEffect){
                LoggedSideEffect.NavigateToWelcome ->
                    findNavController().navigate(LoggedUserFragmentDirections.actionLoggedUserFragmentToWelcomeFragment())
            }
        }
    }
}