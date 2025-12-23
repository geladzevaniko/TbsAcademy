package com.example.projecttemplate.presentation.screen.register


import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentRegisterBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extension.collectFlow
import com.example.projecttemplate.presentation.extension.etToString
import com.example.projecttemplate.presentation.extension.snackBar
import com.example.projecttemplate.presentation.screen.register.adapter.DepartmentAdapter
import com.example.projecttemplate.presentation.screen.register.model.RegisterModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterFragment : BaseFragment<FragmentRegisterBinding>(
    bindingInflater = FragmentRegisterBinding::inflate) {

    private val viewModel: RegisterViewModel by viewModels()

    override fun bind() {
        setUpDepartment()
        listeners()
        observes()
    }

    override fun listeners() {
        register()
        navigateToLogin()
    }

    override fun observes() {
        collectFlow(viewModel.sideEffect){ sideEffect ->
            handleSideEffect(sideEffect)
        }
    }

    private fun handleSideEffect(sideEffect: RegisterSideEffect){
        when(sideEffect){
            is RegisterSideEffect.ShowErrorEvent ->
                binding.root.snackBar(sideEffect.errorEvent.getString(requireContext()))
        }
    }

    private fun register(){
        binding.btnCreateAccount.setOnClickListener {
            val user = getRegisterUser()
            println(user)
            viewModel.onEvent(RegisterEvent.Register(user))
        }
    }

    private fun navigateToLogin(){
        binding.tvBtnSignIn.setOnClickListener {
            findNavController().navigate(RegisterFragmentDirections.actionRegisterFragmentToLoginFragment())
        }
    }


    private fun setUpDepartment(){
        val departments = arrayOf("Marketing", "Engineering", "Product", "HR", "Finance", "Design", "Operations", "Special")
        val adapter = DepartmentAdapter(requireContext(), departments)
        binding.departmentDropdown.setAdapter(adapter)
    }

    private fun getRegisterUser() : RegisterModel = with(binding){
        RegisterModel(
            firstName = etFirstName.etToString(),
            lastName = etLastName.etToString(),
            email = etEmail.etToString(),
            phoneNumber = etPhoneNumber.etToString(),
            department = departmentDropdown.etToString(),
            password = etPassword.etToString(),
            confirmPassword = etConfirmPassword.etToString(),
            privacyPolicy = checkboxPolicy.isChecked
        )
    }
}
