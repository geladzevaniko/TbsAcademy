package com.example.projecttemplate.presentation.screen.register

import android.os.Bundle
import android.view.View
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentRegisterBinding
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import com.example.projecttemplate.data.repository.AuthRepository
import com.example.projecttemplate.presentation.view_model.AuthViewModel
import com.example.projecttemplate.presentation.view_model.AuthViewModelFactory
import kotlin.toString


class RegisterFragment : BaseFragment<FragmentRegisterBinding>(
    bindingInflater = FragmentRegisterBinding::inflate) {

    private lateinit var viewModel : AuthViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val repository = AuthRepository(requireContext())
        val factory = AuthViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[AuthViewModel::class.java]
        bind()
    }

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        register()
    }

    private fun register() = with(binding){
        btnRegister.setOnClickListener {
            val field = getFields()
            if (validation(field)){
                viewModel.register(field.email, field.password){ result ->
                    when(result){
                        AuthResult.SUCCESS -> {
                            findNavController().navigate(R.id.action_registerFragment_to_loggedUserFragment)
                            root.snackBar(
                                getString(R.string.success_registration)
                            )
                        }
                        AuthResult.ERROR ->
                            root.snackBar(
                                getString(R.string.error)
                            )
                        AuthResult.SERVER_ERROR ->
                            root.snackBar(
                                getString(R.string.error_server)
                            )
                        AuthResult.CONNECTION_ERROR ->
                            root.snackBar(
                                getString(R.string.error_connection)
                            )
                    }
                }
            }
        }
    }

    private fun validation(field: AuthDto) : Boolean = with(binding){
        return if (field.email.isEmpty() ||  field.password.isEmpty()){
            root.snackBar(getString(R.string.error_empty_field))
            false
        }else if(field.email != "eve.holt@reqres.in"){
            root.snackBar(getString(R.string.error_wrong_email))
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
}