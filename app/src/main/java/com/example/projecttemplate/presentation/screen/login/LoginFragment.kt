package com.example.projecttemplate.presentation.screen.login


import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentLoginBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.etToString
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.screen.login.model.LoginModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginFragment : BaseFragment<FragmentLoginBinding>(
    bindingInflater = FragmentLoginBinding::inflate) {

    private val viewModel: LoginViewModel by viewModels()

    override fun bind() {
        listeners()
        observes()
    }

    override fun listeners() {
        openRegister()
        login()
    }

    override fun observes() {
        handSideEffect()
        handleState()
    }

    private fun handSideEffect(){
        collectFlow(viewModel.sideEffect){ sideEffect ->
            when(sideEffect){
                is LoginSideEffect.NavigateToHome ->
                    findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToHomeFragment())
                is LoginSideEffect.ShowErrorMessage ->
                    binding.root.snackBar(getString(sideEffect.messageRes))
            }
        }
    }

    private fun handleState(){
        collectFlow(viewModel.state){ state ->
            state.error?.let { binding.root.snackBar(state.error) }
            handleLoader(state.loading)
        }
    }

    private fun openRegister(){
        binding.tvBtnSignUp.setOnClickListener {
            findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToRegisterFragment())
        }
    }

    private fun login(){
        binding.btnLogiIn.setOnClickListener {
            val loginUser = gerLoginUser()
            viewModel.onEvent(LoginEvent.Login(loginUser))
        }
    }


    private fun gerLoginUser() : LoginModel = with(binding){
        LoginModel(
            email = etEmail.etToString(),
            password = etPassword.etToString()
        )
    }

    private fun handleLoader(visibility: Boolean){
        binding.loader.isVisible = visibility
    }
}