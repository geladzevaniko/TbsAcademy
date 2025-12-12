package com.example.projecttemplate.presentation.screen.register


import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentRegisterBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.etToString
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.screen.register.model.RegisterModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterFragment : BaseFragment<FragmentRegisterBinding>(
    bindingInflater = FragmentRegisterBinding::inflate) {

    private val viewModel : RegisterViewModel by viewModels()

    override fun bind() {
        listeners()
        observes()
    }

    override fun listeners() {
       register()
    }

    override fun observes() {
        handleSideEffect()
        handleState()
    }

    private fun handleSideEffect(){
        collectFlow(viewModel.sideEffect){ sideEffect ->
            when(sideEffect){
                RegisterSideEffect.NavigateToLogin ->
                    findNavController().navigate(RegisterFragmentDirections.actionRegisterFragmentToLoginFragment())
                is RegisterSideEffect.ShowErrorMessage -> binding.root.snackBar(getString(sideEffect.errorRes))
            }
        }
    }

    private fun handleState(){
        collectFlow(viewModel.state){ state ->
            state.error?.let{
                binding.root.snackBar(state.error)
            }
            handleLoader(state.loading)
        }
    }

    private fun handleLoader(visibility: Boolean){
        binding.loader.isVisible = visibility
    }

    private fun register(){
        binding.btnSignUp.setOnClickListener {
            val registerUser = getRegisterUser()
            viewModel.onEvent(RegisterEvent.Register(registerUser))
            println("working")
        }
    }

    private fun getRegisterUser() : RegisterModel = with(binding){
        RegisterModel(
            email = etEmail.etToString(),
            password = etPassword.etToString(),
            userName = etUserName.etToString(),
            repeatPassword = etConfirmPassword.etToString()
        )
    }

}