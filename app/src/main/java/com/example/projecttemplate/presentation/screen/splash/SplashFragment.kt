package com.example.projecttemplate.presentation.screen.splash


import android.content.Intent
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentSplashBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import android.provider.Settings
import com.example.projecttemplate.R
import com.example.projecttemplate.presentation.extensions.showBlockingDialog
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class SplashFragment : BaseFragment<FragmentSplashBinding>(
    bindingInflater = FragmentSplashBinding::inflate) {

    private val viewModel : SplashViewModel by viewModels()

    override fun onResume() {
        super.onResume()
        viewModel.onEvent(SplashEvent.OnStartSplash)
    }

    override fun bind() {
        observes()
    }

    override fun observes() {
        handleSideEffects()
    }

    private fun handleSideEffects(){
        collectFlow(viewModel.sideEffect){ sideEffect ->
            when(sideEffect){
                SplashSideEffect.NavigateToHome ->
                    findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToHomeFragment())
                SplashSideEffect.ShowGpsDialog -> showGpsDialog()
            }
        }
    }

    private fun showGpsDialog(){
        requireContext().showBlockingDialog(
            title = getString(R.string.gps_required),
            message = getString(R.string.please_enable_gps),
            positiveText = getString(R.string.enable),
            negativeText = getString(R.string.exit),
            onPositive = {
                startActivity(
                    Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                )
            },
            onNegative = {  requireActivity().finish() }
        )
    }

    override fun onPause() {
        super.onPause()
        viewModel.onEvent(SplashEvent.OnStopSplash)
    }

}