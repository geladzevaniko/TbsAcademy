package com.example.projecttemplate.presentation.screen.register

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.setFragmentResult
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentRegisterBinding
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.handleButton
import dagger.hilt.android.AndroidEntryPoint
import kotlin.toString

@AndroidEntryPoint
class RegisterFragment : BaseFragment<FragmentRegisterBinding>(
    bindingInflater = FragmentRegisterBinding::inflate) {

    private val viewModel: RegisterViewModel by viewModels()


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        register()
        handleEvents()
    }

    private fun register() = with(binding){
        btnRegister.setOnClickListener {
            val field = getFields()
            if (validation(field)){
                viewModel.onEvent(RegisterEvent.Register(field.email, field.password))
            }
            loader()
        }
    }

    private fun handleEvents(){
        collectFlow(viewModel.sideEffect){ event ->
            when(event){
                RegisterSideEffect.NavigateToLogin ->{
                    findNavController().navigate(RegisterFragmentDirections.actionRegisterFragmentToLoginFragment())
                    sendFields()
                }
                is RegisterSideEffect.ShowError -> binding.root.snackBar(event.errorMessage)
            }
        }
    }

    private fun loader() = with(binding){
        collectFlow(viewModel.state){ state ->
            loader.isVisible = state.loader
            btnRegister.handleButton(state.loader)
        }
    }

    private fun sendFields(){
        val field = getFields()
        val bundle = bundleOf().apply {
            putParcelable(FIELDS_KEY, field)
        }
        setFragmentResult(FIELDS_REQUEST, bundle)
    }

    private fun validation(field: AuthDto) : Boolean = with(binding){
        val repeatPassword = etRepeatPassword.text.toString()
        return if (field.email.isEmpty() ||  field.password.isEmpty() || repeatPassword.isEmpty()){
            root.snackBar(getString(R.string.error_empty_field))
            false
        }else if(field.email != "eve.holt@reqres.in"){
            root.snackBar(getString(R.string.error_wrong_email))
            false
        }else if (field.password != repeatPassword){
            root.snackBar(getString(R.string.error_password_match))
            false
        }else{
            true
        }
    }

    private fun getFields() : AuthDto = with(binding){
        AuthDto(
            email = etEmail.text.toString().trim(),
            password = etPassword.text.toString()
        )
    }

    companion object{
        const val FIELDS_REQUEST = "fields_request"
        const val FIELDS_KEY = "fields_request"
    }
}