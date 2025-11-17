package com.example.projecttemplate.presentation.screen.register

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentRegisterBinding
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import com.example.projecttemplate.presentation.navigation.NavigationEvent
import com.example.projecttemplate.presentation.view_model.RegisterViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.toString


class RegisterFragment : BaseFragment<FragmentRegisterBinding>(
    bindingInflater = FragmentRegisterBinding::inflate) {

    private val viewModel: RegisterViewModel by viewModel()


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        listeners()
        navigationEvents()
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
                            sendFields(field)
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

    private fun navigationEvents(){
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.navigationEvent.collect { event ->
                    handleNavigation(event)
                }
            }
        }
    }

    private fun handleNavigation(event: NavigationEvent){
        when(event){
            is NavigationEvent.ToLogin ->
                findNavController().navigate(R.id.action_registerFragment_to_loginFragment)
            else -> { }
        }
    }

    private fun sendFields(field: AuthDto){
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