package com.example.projecttemplate.presentation.screen.splash

import android.os.Bundle
import android.view.View
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentSplashBinding
import com.example.projecttemplate.presentation.extensions.collectSideEffect
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import org.koin.androidx.viewmodel.ext.android.viewModel

class SplashFragment : BaseFragment<FragmentSplashBinding>(
    bindingInflater = FragmentSplashBinding::inflate) {

    private val viewModel: SplashViewModel by viewModel()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        listeners()
        viewModel.onEvent(SplashEvent.OnStartSplash)
    }

    override fun listeners() {
        collectSideEffect(viewModel.sideEffect){sideEffect ->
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