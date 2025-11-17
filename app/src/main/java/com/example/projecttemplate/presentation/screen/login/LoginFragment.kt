package com.example.projecttemplate.presentation.screen.login

import android.os.Bundle
import android.view.View
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.setFragmentResultListener
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentLoginBinding
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.data.remote.auth.models.AuthDto
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import com.example.projecttemplate.data.remote.auth.utils.AuthResult
import com.example.projecttemplate.presentation.navigation.NavigationEvent
import com.example.projecttemplate.presentation.screen.register.RegisterFragment.Companion.FIELDS_KEY
import com.example.projecttemplate.presentation.screen.register.RegisterFragment.Companion.FIELDS_REQUEST
import com.example.projecttemplate.presentation.view_model.LoginViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel


@Suppress("DEPRECATION")
class LoginFragment : BaseFragment<FragmentLoginBinding>(
    bindingInflater = FragmentLoginBinding::inflate) {

    private val viewModel: LoginViewModel by viewModel()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        listeners()
        fillUpFields()
        navigationEvents()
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
            is NavigationEvent.ToHome ->
                findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
            else -> { }
        }
    }

    private fun login(field: AuthDto) = with(binding){
        binding.btnLogin.setOnClickListener {
            val rememberMe = checkboxRememberMe.isChecked
            viewModel.login(email = field.email, password = field.password, rememberMe = rememberMe){ result ->
                when(result){
                    AuthResult.SUCCESS ->{
                        root.snackBar(
                            getString(R.string.success_login)
                        )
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