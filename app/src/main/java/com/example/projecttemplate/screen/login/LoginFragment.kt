package com.example.projecttemplate.screen.login

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentLoginBinding
import com.example.projecttemplate.extensions.snackBar
import com.example.projecttemplate.models.UserItem
import com.example.projecttemplate.screen.base.BaseFragment
import com.example.projecttemplate.utils.AuthResult
import com.example.projecttemplate.view_model.AuthViewModel


class LoginFragment : BaseFragment<FragmentLoginBinding>(
    bindingInflater = FragmentLoginBinding::inflate) {

    private val viewModel: AuthViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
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
                        AuthResult.SUCCESS ->
                            root.snackBar(
                                getString(R.string.success_login)
                            )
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

    private fun validation(field: UserItem) : Boolean = with(binding){
        return if (field.email.isEmpty() ||  field.password.isEmpty()){
            root.snackBar(getString(R.string.error_empty_field))
            false
        }else{
            true
        }
    }

    private fun getFields() : UserItem = with(binding){
        UserItem(
            email = etEmail.text.toString().trim(),
            password = etPassword.text.toString()
        )
    }
}