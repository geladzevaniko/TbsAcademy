package com.example.projecttemplate.presentation.screen.register


import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentRegisterBinding
import com.example.projecttemplate.presentation.common.BaseFragment


class RegisterFragment : BaseFragment<FragmentRegisterBinding>(
    bindingInflater = FragmentRegisterBinding::inflate) {

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        binding.etBtnLogin.setOnClickListener {
            findNavController().navigate(RegisterFragmentDirections.actionRegisterFragmentToLoginFragment())
        }
    }

}