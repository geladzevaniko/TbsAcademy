package com.example.projecttemplate.presentation.screen.login

import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentLoginBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.screen.register.RegisterFragmentDirections


class LoginFragment : BaseFragment<FragmentLoginBinding>(
    bindingInflater = FragmentLoginBinding::inflate
) {

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        navigateToRegister()
        navigateToHome()
    }

    private fun navigateToRegister(){
        binding.tvBtnSignUp.setOnClickListener {
            findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToRegisterFragment())
        }
    }

    private fun navigateToHome(){
        binding.btnSignIn.setOnClickListener {
            findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToHomeFragment())
        }
    }

}