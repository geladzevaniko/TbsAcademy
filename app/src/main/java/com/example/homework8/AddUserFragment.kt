package com.example.homework8

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Patterns
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.homework8.databinding.FragmentAddUserBinding
import kotlin.collections.contains

@Suppress("DEPRECATION")
class AddUserFragment : Fragment() {

    private var _binding: FragmentAddUserBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAddUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUp()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setUp(){
        listeners()
        fillFields()
    }

    private fun listeners(){
        addUser()
        returnChangedValues()
        deleteUser()
    }
    private fun addUser() {
        binding.btnAddUser.setOnClickListener {
            val user = getUserValues()
            val bundle = Bundle().apply {
                putParcelable(Keys.USER_KEY, user)
            }
            if (validation() && !isUserExists()) {
                findNavController().navigate(
                    R.id.action_addUserFragment_to_homePageFragment, bundle
                )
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
        val user = getUserValues()
        val oldFirstName = arguments?.getString(Keys.FIRST_NAME)
        val oldLastName = arguments?.getString(Keys.LAST_NAME)
        val oldAge = arguments?.getString(Keys.AGE)

        val newFirstName = user.firstName
        val newLastName = user.lastName
        val newAge = user.age
        return oldFirstName != newFirstName || oldLastName != newLastName || oldAge != newAge
    }
    private fun fillFields() = with(binding){
        val result = arguments?.getBoolean(Keys.SHOW_BUTTONS) ?: false
        if(result){
            editTxtFirstName.setText(arguments?.getString(Keys.FIRST_NAME))
            editTxtLastName.setText(arguments?.getString(Keys.LAST_NAME))
            editTxtAge.setText(arguments?.getString(Keys.AGE))
            editTxtEmail.setText(arguments?.getString(Keys.EMAIL))
            editTxtEmail.isEnabled = false
            btnAddUser.visibility = View.GONE
            btnUpdateUser.visibility = View.VISIBLE
            btnRemoveUser.visibility = View.VISIBLE
        }
    }
    private fun isUserExists(): Boolean = with(binding){
        val existingEmails = arguments?.getStringArray(Keys.EXISTING_EMAILS) ?: arrayOf()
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
            const val FIRST_NAME = "first_name"
            const val LAST_NAME = "last_name"
            const val AGE = "age"
            const val EMAIL = "email"
            const val SHOW_BUTTONS = "show_buttons"
            const val UPADATED_USER_KEY = "updated_user_key"
            const val DELETED_USER_EMAIL = "deleted_user_email"
        }
    }
}