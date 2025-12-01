package com.example.projecttemplate.presentation.screen.register

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.setFragmentResult
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentRegisterBinding
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.domain.model.auth.RegisterUser
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.handleButton
import com.example.projecttemplate.presentation.screen.register.mapper.toPresentation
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
            viewModel.onEvent(RegisterEvent.Register(field))
            loader()
        }
    }

    private fun handleEvents() = with(binding){
        collectFlow(viewModel.sideEffect){ event ->
            when(event){
                RegisterSideEffect.NavigateToLogin ->{
                    findNavController().navigate(RegisterFragmentDirections.actionRegisterFragmentToLoginFragment())
                    sendFields()
                }
                is RegisterSideEffect.ShowError -> root.snackBar(event.errorMessage)
                is RegisterSideEffect.ShowErrorMessage -> root.snackBar(getString(event.messageRes))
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
            putParcelable(FIELDS_KEY, field.toPresentation())
        }
        setFragmentResult(FIELDS_REQUEST, bundle)
    }

    private fun getFields() : RegisterUser = with(binding){
        RegisterUser(
            email = etEmail.text.toString().trim(),
            password = etPassword.text.toString(),
            repeatPassword =  etRepeatPassword.text.toString()
        )
    }

    companion object{
        const val FIELDS_REQUEST = "fields_request"
        const val FIELDS_KEY = "fields_request"
    }
}