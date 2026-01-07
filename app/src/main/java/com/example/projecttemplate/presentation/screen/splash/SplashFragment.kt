package com.example.projecttemplate.presentation.screen.splash

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentSplashBinding
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SplashFragment : BaseFragment<FragmentSplashBinding>(
    bindingInflater = FragmentSplashBinding::inflate) {

    private val viewModel: SplashViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun onResume() {
        super.onResume()
        viewModel.onEvent(SplashEvent.OnStartSplash)
    }

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        collectFlow(viewModel.sideEffect){ sideEffect ->
            when(sideEffect){
                SplashSideEffect.NavigateToHome ->
                    findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToHomeFragment())

                SplashSideEffect.NavigateToWelcome ->
                    findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToWelcomeFragment())
            }
        }
    }

    override fun onPause() {
        super.onPause()
        viewModel.onEvent(SplashEvent.OnStopSplash)
    }

}