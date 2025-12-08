package com.example.projecttemplate.presentation.screen.login

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentLoginBinding
import com.example.projecttemplate.databinding.FragmentSplashBinding
import com.example.projecttemplate.databinding.FragmentSplashBinding.inflate
import com.example.projecttemplate.presentation.common.BaseFragment


class LoginFragment : BaseFragment<FragmentLoginBinding>(
    bindingInflater = FragmentLoginBinding::inflate) {

    override fun bind() {
        listeners()
    }

    override fun listeners() {
     binding.tvBtnSignUp.setOnClickListener {
         findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToRegisterFragment())
     }
    }
}