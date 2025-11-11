package com.example.projecttemplate.screen.welcome

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentWelcomeBinding
import com.example.projecttemplate.screen.base.BaseFragment

class WelcomeFragment : BaseFragment<FragmentWelcomeBinding>(
    bindingInflater = FragmentWelcomeBinding::inflate) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        openRegister()
        openLogin()
    }

    private fun openRegister(){
        binding.btnRegister.setOnClickListener {
            findNavController().navigate(R.id.action_welcomeFragment_to_registerFragment)
        }
    }

    private fun openLogin(){
        binding.btnLogin.setOnClickListener {
            findNavController().navigate(R.id.action_welcomeFragment_to_loginFragment)
        }
    }
}