package com.example.projecttemplate.presentation.screen.splash

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentSplashBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SplashFragment : BaseFragment<FragmentSplashBinding>(
    bindingInflater = FragmentSplashBinding::inflate
) {
    private val viewModel : SplashViewModel by viewModels()

    override fun onResume() {
        super.onResume()
        viewModel.onEvent(SplashEvent.OnStartSplash)
    }

    override fun bind() {
        observes()
    }

    override fun observes() {
        collectFlow(viewModel.sideEffect){sideEffect ->
            when(sideEffect){
                SplashSideEffect.NavigateToHome ->
                    findNavController().navigate(
                    SplashFragmentDirections.actionSplashFragmentToHomeFragment())
                SplashSideEffect.NavigateToLogin -> {
                    findNavController().navigate(
                        SplashFragmentDirections.actionSplashFragmentToLoginFragment())
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        viewModel.onEvent(SplashEvent.OnStopSplash)
    }
}