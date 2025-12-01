package com.example.projecttemplate.presentation.screen.add_user

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.databinding.FragmentAddUserBinding
import com.example.projecttemplate.domain.model.local_user.LocalUser
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.models.LocalUserItem
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddUserFragment : BaseFragment<FragmentAddUserBinding>(
    bindingInflater = FragmentAddUserBinding::inflate) {

    private val viewModel: AddUserViewModel by  viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        saveUser()
        readUserData()
        handleSideEffects()
    }

    private fun saveUser(){
        binding.btnSave.setOnClickListener {
            val user = getUser()
            viewModel.onEvent(AddUserEvent.SaveUser(user))
        }
    }

    private fun handleSideEffects(){
        collectFlow(viewModel.sideEffect){ sideEffects ->
            when(sideEffects){
                is AddUserSideEffect.ShowError ->
                    binding.root.snackBar(getString(sideEffects.messageRes))

                AddUserSideEffect.NavigateToLocalProfile ->
                    findNavController().navigate(AddUserFragmentDirections.actionAddUserFragmentToLocalProfileFragment())
            }
        }
    }

    private fun readUserData(){
        binding.btnReade.setOnClickListener {
            collectFlow(viewModel.userData){ usersData ->
                viewModel.onEvent(AddUserEvent.ReadUserData(usersData))
            }
        }
    }

    private fun getUser() : LocalUser = with(binding){
        LocalUser(
            firstName = etFirstName.text.toString(),
            lastName = etLastName.text.toString(),
            email = etEmail.text.toString()
        )
    }

}