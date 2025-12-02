package com.example.projecttemplate.presentation.screen.security

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentSecurityBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.screen.security.adapter.NumpadItemAdapter
import com.example.projecttemplate.presentation.screen.extension.collectFlow
import com.example.projecttemplate.presentation.screen.security.model.ButtonUsage
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SecurityFragment : BaseFragment<FragmentSecurityBinding>(
    FragmentSecurityBinding::inflate) {

    private val viewModel: SecurityViewModel by viewModels()
    private val numpadAdapter: NumpadItemAdapter by lazy { NumpadItemAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        observe()
        listeners()
    }


    override fun listeners() {
        numpadClickListener()
        handleSideEffect()
    }

    override fun observe() {
        setupNumpadRecycler()
    }

    private fun setupNumpadRecycler() = with(binding){
        recyclerNumpad.apply {
            layoutManager = GridLayoutManager(requireContext(), 3)
            adapter = numpadAdapter
        }

        collectFlow(viewModel.numpadList){
            numpadAdapter.submitList(it)
        }

    }

    private fun handleSideEffect(){
        collectFlow(viewModel.sideEffect){ sideEffect ->
            when(sideEffect){
                is SecuritySideEffect.ShowMessage ->
                    binding.root.snackBar(getString(sideEffect.showMessage))
            }
        }
    }

    private fun numpadClickListener(){
        numpadAdapter.onClick = { clickedButton ->
            when(clickedButton.usage){
                ButtonUsage.DIGIT -> viewModel.onEvent(SecurityEvent.GetPassCode(clickedButton.text!!))
                ButtonUsage.BACKSPACE -> viewModel.onEvent(SecurityEvent.RemoveLastDigit)
                ButtonUsage.FINGERPRINT -> TODO()
            }
            showTypingAsDots()
        }
    }

    private fun showTypingAsDots() = with(binding){
        val dots = listOf(dot1, dot2, dot3, dot4)
        collectFlow(viewModel.passcode){ passcode ->

            dots.forEach { dot ->
                dot.setBackgroundResource(R.drawable.passcode_circle_gray)
            }

            for (i in 0 until  passcode.size) {
                dots[i].setBackgroundResource(R.drawable.passcode_circle_green)
            }
        }
    }

}