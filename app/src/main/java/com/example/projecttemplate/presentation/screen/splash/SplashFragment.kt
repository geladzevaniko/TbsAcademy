package com.example.projecttemplate.presentation.screen.splash

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.data.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashFragment : Fragment(R.layout.fragment_splash) {

    private val authRepository by lazy { AuthRepository(requireContext()) }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            delay(1200)

            val token = authRepository.getToken()
            token?.let {
                Log.d("Token", token)

            }

            if (!token.isNullOrEmpty()){
                findNavController().navigate(R.id.action_splashFragment_to_loggedUserFragment)
            }else{
                findNavController().navigate(R.id.action_splashFragment_to_welcomeFragment)
            }
        }
    }

}