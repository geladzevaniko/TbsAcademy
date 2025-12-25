package com.example.projecttemplate.presentation.screen.login

import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentLoginBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extension.collectFlow
import com.example.projecttemplate.presentation.extension.etToString
import com.example.projecttemplate.presentation.extension.snackBar
import com.example.projecttemplate.presentation.screen.login.model.LoginModel
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class LoginFragment : BaseFragment<FragmentLoginBinding>(
    bindingInflater = FragmentLoginBinding::inflate
) {

    private val viewModel: LoginViewModel by viewModels()

    override fun bind() {
        listeners()
        observes()
    }

    override fun listeners() {
        navigateToRegister()
        login()
    }

    override fun observes() {
        collectFlow(viewModel.sideEffect){sideEffect ->
            handleSideEffect(sideEffect)
        }

        collectFlow(viewModel.state){ state ->
            binding.loader.isVisible = state.loader
            state.error?.let {
                binding.root.snackBar(state.error)
            }
        }
    }

    private fun handleSideEffect(sideEffect: LoginSideEffect){
        when(sideEffect){
            LoginSideEffect.NavigateToHome ->
                findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToHomeFragment())
            is LoginSideEffect.ShowErrorEvent -> binding.root.snackBar(sideEffect.errorEvent.getString(requireContext()))
        }
    }

    private fun login(){
        binding.btnSignIn.setOnClickListener {
            val loginUser = getLoginUser()
            viewModel.onEvent(LoginEvent.LoginUser(loginUser))
        }
    }

    private fun navigateToRegister(){
        binding.tvBtnSignUp.setOnClickListener {
            findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToRegisterFragment())
        }
    }


    private fun getLoginUser() : LoginModel = with(binding){
        LoginModel(
            email = etEmail.etToString(),
            password = etPassword.etToString(),
            rememberMe = checkboxRememberMe.isChecked
        )
    }
}