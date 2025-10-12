package com.example.homework8

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Patterns
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework8.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val userList = mutableListOf<MutableList<String>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        listeners()

    }

    private fun listeners() {
        addUser()
        removeUser()
        updateUser()
    }

    @SuppressLint("SetTextI18n")
    private fun addUser() = with(binding) {
        btnAddUser.setOnClickListener {
            val user = getUserValues()
            if (validation() && !isUserExists()) {
                userList.add(mutableListOf(user.firstName, user.lastName, user.age, user.email))
                txtViewActiveUsers.text = "${getString(R.string.active_users)} ${userList.size}"
                binding.root.snackBar(getString(R.string.user_added_successfully))
                operationSuccess()
                clearFields()
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun removeUser() = with(binding) {
        var counter = 0
        btnRemoveUser.setOnClickListener {
            val user = getUserValues()
            if (user.email.isNotEmpty()) {
                for (i in 0 until userList.size) {
                    if (userList[i].contains(user.email)) {
                        userList.removeAt(i)
                        counter++
                        txtViewActiveUsers.text =
                            "${getString(R.string.active_users)} ${userList.size}"
                        txtViewDeletedUsers.text = "${getString(R.string.deleted_users)} $counter"
                        root.snackBar(getString(R.string.user_deleted_successfully))
                        operationSuccess()
                        clearFields()
                        break
                    } else {
                        root.snackBar(getString(R.string.email_does_not_exists))
                        operationError()
                    }
                }
            } else {
                root.snackBar(getString(R.string.to_remove_user_you_need_user_email))
                operationError()
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun updateUser() = with(binding) {
        btnUpdateUser.setOnClickListener {
            val user = getUserValues()
            if (user.email.isNotEmpty()) {
                for (i in 0 until userList.size) {
                    if (userList[i].contains(user.email)) {
                        if (user.firstName.isEmpty() && user.lastName.isEmpty() && user.age.isEmpty()) {
                            root.snackBar(getString(R.string.you_must_fill_to_update))
                            break
                        } else {
                            txtViewBeforeUpdate.text =
                                "${getString(R.string.user_before_update)} ${userList[i]}"
                        }
                        if (user.firstName.isNotEmpty()) userList[i][0] = user.firstName
                        if (user.lastName.isNotEmpty()) userList[i][1] = user.lastName
                        if (user.age.isNotEmpty()) userList[i][2] = user.age
                        txtViewAfterUpdate.text =
                            "${getString(R.string.user_after_update)} ${userList[i]}"
                        operationSuccess()
                        operationSuccess()
                    } else {
                        root.snackBar(getString(R.string.email_does_not_exists))
                        operationError()
                    }
                }
            } else {
                root.snackBar(getString(R.string.to_update_user_you_need_user_email))
                operationError()
            }
        }
    }

    private fun isUserExists(): Boolean {
        val user = getUserValues()
        var result = false
        for (i in 0 until userList.size) {
            if (userList[i].contains(user.email)) {
                binding.root.snackBar(getString(R.string.user_already_exists))
                operationError()
                result = true
            }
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
    private fun operationSuccess() = with(binding) {
        txtViewOperationStatus.text =
            "${getString(R.string.operation_status)} ${getString(R.string.success)}"
        txtViewOperationStatus.setTextColor(resources.getColor(R.color.green, theme))
    }

    @SuppressLint("SetTextI18n")
    private fun operationError() = with(binding) {
        txtViewOperationStatus.text =
            "${getString(R.string.operation_status)} ${getString(R.string.error)}"
        txtViewOperationStatus.setTextColor(resources.getColor(R.color.red, theme))
    }

    private fun clearFields() = with(binding) {
        editTxtFirstName.setText("")
        editTxtLastName.setText("")
        editTxtAge.setText("")
        editTxtEmail.setText("")
    }

    private data class User(
        val firstName: String,
        val lastName: String,
        val age: String,
        val email: String
    )

    private fun getUserValues(): User = with(binding) {
        User(
            firstName = editTxtFirstName.text.toString(),
            lastName = editTxtLastName.text.toString(),
            age = editTxtAge.text.toString(),
            email = editTxtEmail.text.toString()
        )
    }

}