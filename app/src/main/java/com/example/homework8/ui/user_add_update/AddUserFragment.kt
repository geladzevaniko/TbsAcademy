package com.example.homework8.ui.user_add_update

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Patterns
import android.view.View
import androidx.navigation.fragment.findNavController
import com.example.homework8.ui.base.BaseFragment
import com.example.homework8.R
import com.example.homework8.model.User
import com.example.homework8.databinding.FragmentAddUserBinding
import com.example.homework8.extentions.snackBar

@Suppress("DEPRECATION")
class AddUserFragment : BaseFragment<FragmentAddUserBinding>(
    bindingInflater= FragmentAddUserBinding::inflate) {
    private var existingEmails : Array<String> = arrayOf()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind(){
        listeners()
        fillFields()
        fragmentListeners()
    }

    override fun listeners(){
        addUser()
        returnChangedValues()
        deleteUser()
    }

    private fun fragmentListeners(){
        parentFragmentManager.setFragmentResultListener(Keys.RESULT_EMAIL, this)
        {_, bundle ->
            existingEmails = bundle.getStringArray(Keys.EXISTING_EMAILS) ?: arrayOf()
        }
    }

    private fun addUser() {
        binding.btnAddUser.setOnClickListener {
            val user = getUserValues()
            val bundle = Bundle().apply {
                putParcelable(Keys.USER_KEY, user)
            }
            if (validation() && !isUserExists()) {
                findNavController().navigate(R.id.action_addUserFragment_to_homePageFragment, bundle)
                binding.root.snackBar(message = getString(R.string.user_added_successfully))
            }
        }
    }

    private fun returnChangedValues(){
        binding.btnUpdateUser.setOnClickListener {
            val user = getUserValues()
            if(validation() && isChanged()){
                val bundle = Bundle().apply {
                    putParcelable(Keys.UPADATED_USER_KEY, user)
                }
                findNavController().navigate(R.id.action_addUserFragment_to_homePageFragment, bundle)
            }else{
                binding.root.snackBar(message = getString(R.string.user_is_not_changed_or_empty))
                operationError()
            }
        }
    }

    private fun deleteUser(){
        binding.btnRemoveUser.setOnClickListener {
            val user = getUserValues()
            val bundle = Bundle().apply {
                putString(Keys.DELETED_USER_EMAIL, user.email)
            }
            findNavController().navigate(R.id.action_addUserFragment_to_homePageFragment, bundle)
        }
    }

    private fun isChanged() :Boolean{
        val randomUser = arguments?.getParcelable<User>(Keys.UPDATE_USER)!!
        val user = getUserValues()

        val oldFirstName = randomUser.firstName
        val oldLastName = randomUser.lastName
        val oldAge = randomUser.age

        val newFirstName = user.firstName
        val newLastName = user.lastName
        val newAge = user.age
        return oldFirstName != newFirstName || oldLastName != newLastName || oldAge != newAge
    }

    private fun fillFields() = with(binding){
        val user = arguments?.getParcelable<User>(Keys.UPDATE_USER)
        user?.let{
            editTxtFirstName.setText(user.firstName)
            editTxtLastName.setText(user.lastName)
            editTxtAge.setText(user.age)
            editTxtEmail.setText(user.email)
            editTxtEmail.isEnabled = false
            btnAddUser.visibility = View.GONE
            btnUpdateUser.visibility = View.VISIBLE
            btnRemoveUser.visibility = View.VISIBLE
        }
    }

    private fun isUserExists(): Boolean = with(binding){
        val inputedEmail = editTxtEmail.text.toString()
        var result = false

        if(existingEmails.contains(inputedEmail)){
            root.snackBar(getString(R.string.user_already_exists))
            operationError()
            result = true
        }
        return result
    }

    private fun validation(): Boolean = with(binding) {
        val user = getUserValues()
        return if (user.firstName.isEmpty() || user.lastName.isEmpty() || user.age.isEmpty() || user.email.isEmpty()) {
            root.snackBar(message = getString(R.string.all_field_must_filled))
            operationError()
            false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(user.email).matches()) {
            root.snackBar(message = getString(R.string.email_is_not_valid))
            operationError()
            false
        } else {
            true
        }
    }

    @SuppressLint("SetTextI18n")
    private fun operationError() = with(binding) {
        txtViewOperationStatus.text =
            "${getString(R.string.operation_status)} ${getString(R.string.error)}"
        txtViewOperationStatus.setTextColor(resources.getColor(R.color.red))
    }

    private fun getUserValues(): User = with(binding) {
        User(
            firstName = editTxtFirstName.text.toString(),
            lastName = editTxtLastName.text.toString(),
            age = editTxtAge.text.toString(),
            email = editTxtEmail.text.toString()
        )
    }

    class Keys{
        companion object{
            const val USER_KEY = "user_key"
            const val EXISTING_EMAILS = "existing_emails"
            const val RESULT_EMAIL = "email_result"
            const val UPDATE_USER = "update_user"
            const val UPADATED_USER_KEY = "updated_user_key"
            const val DELETED_USER_EMAIL = "deleted_user_email"
        }
    }
}