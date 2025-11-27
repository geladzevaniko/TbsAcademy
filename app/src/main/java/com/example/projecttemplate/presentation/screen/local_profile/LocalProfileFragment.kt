package com.example.projecttemplate.presentation.screen.local_profile

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentLocalProfileBinding
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LocalProfileFragment : BaseFragment<FragmentLocalProfileBinding>(
    bindingInflater = FragmentLocalProfileBinding::inflate) {

    private val viewModel: LocalProfileViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        showUserData()
        listeners()
    }

    override fun listeners() {
        clearUserData()
        handleSideEffects()
    }

    private fun showUserData() = with(binding){
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.userData.collect { userData ->
                tvUserNameText.text = userData.firstName.plus(" ").plus(userData.lastName)
                tvUserEmail.text = userData.email
            }
        }
    }

    private fun clearUserData(){
        binding.btnClear.setOnClickListener {
            viewModel.onEvent(LocalProfileEvent.ClearUserData)
        }
    }

    private fun handleSideEffects(){
        collectFlow(viewModel.sideEffect){sideEffect ->
            when(sideEffect){
                LocalProfileSideEffect.NavigateToAddUser ->
                    findNavController().popBackStack()
            }
        }
    }
}