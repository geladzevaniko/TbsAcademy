package com.example.projecttemplate.presentation.screen.splash

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentSplashBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.screen.extension.collectFlow


class SplashFragment : BaseFragment<FragmentSplashBinding>(bindingInflater = FragmentSplashBinding::inflate) {

    private val viewModel: SplashViewModel by viewModels()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.onEvent(SplashEvent.OnStartSplash)
        bind()
    }

    override fun bind() {
        observe()
    }

    override fun observe() {
        collectFlow(viewModel.sideEffect){ sideEffect ->
            when(sideEffect){
                SplashSideEffect.NavigateToSecurity -> findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToSecurityFragment())
            }
        }
    }

    override fun onPause() {
        super.onPause()
        viewModel.onEvent(SplashEvent.OnStopSplash)
    }

}