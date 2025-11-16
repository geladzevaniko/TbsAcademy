package com.example.projecttemplate.presentation.screen.splash

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.presentation.view_model.LoggedViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class SplashFragment : Fragment(R.layout.fragment_splash) {

    private val viewModel: LoggedViewModel by viewModel()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.RESUMED){
                viewModel.autoLogin { autoLogin ->
                    if (autoLogin){
                        findNavController().navigate(R.id.action_splashFragment_to_homeFragment)
                    }else{
                        findNavController().navigate(R.id.action_splashFragment_to_welcomeFragment)
                    }
                }
            }
        }
    }

}