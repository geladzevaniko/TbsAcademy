package com.example.projecttemplate.presentation.screen.logged_user

import android.os.Bundle
import android.view.View
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentLoginedUserBinding
import com.example.projecttemplate.presentation.extensions.collectSideEffect
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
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
                viewModel.onEvent(LoggedEvent.LogOut)
            }
        }

        collectSideEffect(viewModel.sideEffect){sideEffect ->
            when(sideEffect){
                LoggedSideEffect.NavigateToWelcome ->
                    findNavController().navigate(LoggedUserFragmentDirections.actionLoggedUserFragmentToWelcomeFragment())
            }
        }
    }
}