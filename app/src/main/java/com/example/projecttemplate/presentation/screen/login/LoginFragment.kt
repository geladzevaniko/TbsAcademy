package com.example.projecttemplate.presentation.screen.login

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.setFragmentResultListener
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentLoginBinding
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.handleButton
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.screen.register.RegisterFragment.Companion.FIELDS_KEY
import com.example.projecttemplate.presentation.screen.register.RegisterFragment.Companion.FIELDS_REQUEST
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
@Suppress("DEPRECATION")
class LoginFragment : BaseFragment<FragmentLoginBinding>(
    bindingInflater = FragmentLoginBinding::inflate) {

    private val viewModel: LoginViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        listeners()
        fillUpFields()
        handleEvents()
    }

    override fun listeners() {
        checkInputs()
    }

    private fun checkInputs() = with(binding){
        val watcher = {
            val fields = getFields()
            if (fields.email == "eve.holt@reqres.in" && fields.password.isNotEmpty()){
                btnLogin.isEnabled = true
                btnLogin.alpha = 1f
                login(fields)
            }else{
                btnLogin.isEnabled = false
                btnLogin.alpha = 0.5f
            }
        }
        etEmail.addTextChangedListener{watcher()}
        etPassword.addTextChangedListener{watcher()}
    }

    private fun handleEvents(){
        collectFlow(viewModel.sideEffect){ sideEffect ->
            when(sideEffect){
                LoginSideEffect.NavigateToHome ->
                    findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToHomeFragment())

                is LoginSideEffect.ShowError -> binding.root.snackBar(sideEffect.errorMessage)
            }
        }
    }

    private fun login(field: AuthDto) = with(binding){
        binding.btnLogin.setOnClickListener {
            val rememberMe = checkboxRememberMe.isChecked
            viewModel.onEvent(LoginEvent.Login(field.email, field.password, rememberMe))
            loader()
        }
    }

    private fun loader() = with(binding){
        collectFlow(viewModel.state){ state ->
            loader.isVisible = state.loader
            btnLogin.handleButton(state.loader)
        }
    }


    private fun fillUpFields() = with(binding){
        setFragmentResultListener(FIELDS_REQUEST){_, bundle ->
            val field = bundle.getParcelable<AuthDto>(FIELDS_KEY)
            field?.let {
                etEmail.setText(field.email)
                etPassword.setText(field.password)
            }
        }
    }

    private fun getFields() : AuthDto = with(binding){
        AuthDto(
            email = etEmail.text.toString().trim(),
            password = etPassword.text.toString()
        )
    }
}