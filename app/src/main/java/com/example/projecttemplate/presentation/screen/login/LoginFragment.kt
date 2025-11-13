package com.example.projecttemplate.presentation.screen.login

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentLoginBinding
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import com.example.projecttemplate.data.repository.AuthRepository
import com.example.projecttemplate.presentation.view_model.AuthViewModel
import com.example.projecttemplate.presentation.view_model.AuthViewModelFactory


class LoginFragment : BaseFragment<FragmentLoginBinding>(
    bindingInflater = FragmentLoginBinding::inflate) {

    private lateinit var viewModel: AuthViewModel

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
        login()
    }

    private fun login() = with(binding){
        binding.btnLogin.setOnClickListener {
            val field = getFields()
            if (validation(field)){
                viewModel.login(field.email, field.password){ result ->
                    when(result){
                        AuthResult.SUCCESS ->{
                            root.snackBar(
                                getString(R.string.success_login)
                            )
                            findNavController().navigate(R.id.action_loginFragment_to_loggedUserFragment)
                        }
                        AuthResult.ERROR ->
                            root.snackBar(
                                getString(R.string.error)
                            )
                        AuthResult.SERVER_ERROR ->
                            root.snackBar(
                                getString(R.string.error_unknown_user)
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