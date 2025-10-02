package com.example.homework5

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var usersList = mutableMapOf<String, String>()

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

        val saveBtn = binding.btnAddUser
        val getUserInfoBtn = binding.btnGetUserInfo
        val usersQuantity = binding.txtViewUsersQuantity
        val printUserInfo = binding.textViewGetInfo



        saveBtn.setOnClickListener {
            if (fieldValidation()){
                val users = createUsersList()
                usersQuantity.text = "${getString(R.string.users_quantity_increas)} ${users.size}"
            }
        }

        getUserInfoBtn.setOnClickListener {
            val user = getUserInfo()
            printUserInfo.text = user
        }

    }

    private fun fieldValidation(): Boolean{
        val email = binding.editTextMail
        val fullName = binding.editTextFullname
        val emailTxt = email.text.toString()
        val fullNameTxt = fullName.text.toString()
        var valdationCheck = true
        val emailCheker = android.util.Patterns.EMAIL_ADDRESS.matcher(emailTxt).matches()

        if (emailTxt.isEmpty()){
            email.error = getString(R.string.error_mail_empty)
            valdationCheck = false
        }else if(!emailCheker){
            email.error = getString(R.string.error_mail_valid)
            valdationCheck = false
        }else if(usersList[emailTxt] != null){
            email.error = getString(R.string.error_mail_used)
            valdationCheck = false
        }

        if (fullNameTxt.isEmpty()){
            fullName.error = getString(R.string.error_name_empty)
            valdationCheck = false
        }

        return valdationCheck
    }

    private fun createUsersList(): Map<String, String>{
        val email = binding.editTextMail
        val fullName = binding.editTextFullname
        val emailTxt = email.text.toString()
        val fullNameTxt = fullName.text.toString()

        usersList[emailTxt] = fullNameTxt
        email.setText("")
        fullName.setText("")
        return usersList
    }

    private fun getUserInfo(): String{
        val email = binding.editTextMailChek
        val emailTxt = email.text.toString()
        var result = ""

        if (emailTxt.isEmpty()) {
            email.error = getString(R.string.error_mail_empty)
        }else if(usersList[emailTxt] == null){
            result = getString(R.string.error_user_exists)
        }else{
            result = "${getString(R.string.print_full_name)} ${usersList[emailTxt]}\n" +
                    "${getString(R.string.print_email)} $emailTxt"
        }

        email.setText("")
        return result
    }
}