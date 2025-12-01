package com.example.projecttemplate.presentation.screen.login

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.setFragmentResultListener
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentLoginBinding
import com.example.projecttemplate.domain.model.auth.LoginUser
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.handleButton
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.screen.register.RegisterFragment.Companion.FIELDS_KEY
import com.example.projecttemplate.presentation.screen.register.RegisterFragment.Companion.FIELDS_REQUEST
import com.example.projecttemplate.presentation.screen.register.RegisterModel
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
            val loginModel = getFields()
            if (loginModel.email == "eve.holt@reqres.in" && loginModel.password.isNotEmpty()){
                btnLogin.isEnabled = true
                btnLogin.alpha = 1f
                login()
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

    private fun login() = with(binding){
        binding.btnLogin.setOnClickListener {
            val loginModel = getFields()
            viewModel.onEvent(LoginEvent.Login(loginModel))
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
            val field = bundle.getParcelable<RegisterModel>(FIELDS_KEY)
            field?.let {
                etEmail.setText(field.email)
                etPassword.setText(field.password)
            }
        }
    }

    private fun getFields() : LoginUser = with(binding){
        LoginUser(
            email = etEmail.text.toString().trim(),
            password = etPassword.text.toString(),
            rememberMe = checkboxRememberMe.isChecked
        )
    }
}