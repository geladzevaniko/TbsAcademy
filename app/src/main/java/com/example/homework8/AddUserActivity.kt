package com.example.homework8

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework8.databinding.ActivityAddUserBinding

class AddUserActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddUserBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_user)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityAddUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setUp()
    }

    private fun setUp(){
        listeners()
        fillFields()
    }

    private fun listeners() {
        addUser()
        returnChangedValues()
        deleteUser()
    }

    @SuppressLint("SetTextI18n")
    private fun addUser() = with(binding) {
        btnAddUser.setOnClickListener {
            val user = getUserValues()
            if (validation() && !isUserExists()) {
                val intent = Intent()
                intent.putExtra(Keys.USER_KEY, user)
                setResult(RESULT_OK, intent)
                finish()
            }
        }
    }

    private fun returnChangedValues() = with(binding){
        btnUpdateUser.setOnClickListener {
            val user = getUserValues()
            if(validation() && isChanged()){
                val intent = Intent()
                intent.putExtra(Keys.UPADATED_USER_KEY, user)
                setResult(RESULT_OK, intent)
                finish()
            }else{
                root.snackBar(message = getString(R.string.user_is_not_changed_or_empty))
            }
        }
    }

    private fun deleteUser(){
        binding.btnRemoveUser.setOnClickListener {
            val user = getUserValues()
            val intent = Intent()
            intent.putExtra(Keys.DELETED_USER_EMAIL, user.email)
            setResult(RESULT_OK, intent)
            finish()
        }
    }

    private fun isChanged() :Boolean{
        val user = getUserValues()
        val oldFirstName = intent.getStringExtra(Keys.FIRST_NAME)
        val oldLastName = intent.getStringExtra(Keys.LAST_NAME)
        val oldAge = intent.getStringExtra(Keys.AGE)

        val newFirstName = user.firstName
        val newLastName = user.lastName
        val newAge = user.age
        return oldFirstName != newFirstName || oldLastName != newLastName || oldAge != newAge
    }

    private fun fillFields() = with(binding){
        val result = intent.getBooleanExtra(Keys.SHOW_BUTTONS, false)
        if(result){
            editTxtFirstName.setText(intent.getStringExtra(Keys.FIRST_NAME))
            editTxtLastName.setText(intent.getStringExtra(Keys.LAST_NAME))
            editTxtAge.setText(intent.getStringExtra(Keys.AGE))
            editTxtEmail.setText(intent.getStringExtra(Keys.EMAIL))
            editTxtEmail.isEnabled = false
            btnAddUser.visibility = View.GONE
            btnUpdateUser.visibility = View.VISIBLE
            btnRemoveUser.visibility = View.VISIBLE
        }
    }

    private fun isUserExists(): Boolean = with(binding){
        val existingEmails = intent.getStringArrayExtra(Keys.EXISTING_EMAILS) ?: arrayOf()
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
        txtViewOperationStatus.setTextColor(resources.getColor(R.color.red, theme))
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