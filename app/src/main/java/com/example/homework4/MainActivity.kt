package com.example.homework4

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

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
        setSupportActionBar(binding.toolbar)

        val email = binding.editTextEmail
        val userName= binding.editTextUsername
        val firstName = binding.editTextFirstname
        val lastName = binding.editTextLastname
        val age = binding.editTextAge

        val saveBtn = binding.btnSave
        val clearBtn = binding.btnClear
        val againBtn = binding.btnAgain

        saveBtn.setOnClickListener {
            val emailTxt = email.text.toString()
            val userNameTxt= userName.text.toString()
            val firstNameTxt = firstName.text.toString()
            val lastNameTxt = lastName.text.toString()
            val ageTxt = age.text.toString()
            val mailChecker = android.util.Patterns.EMAIL_ADDRESS.matcher(emailTxt).matches();
            val textView = binding.txtArea
            var validationError = false

            if (emailTxt.isEmpty()) {
                email.error = getString(R.string.error_email_empty)
                validationError = true
            }else if(!mailChecker){
                email.error = getString(R.string.error_email_invalid)
                validationError = true
            }
            if (userNameTxt.isEmpty()) {
                userName.error = getString(R.string.error_username_empty)
                validationError = true
            }else if(userNameTxt.length < 10){
                userName.error = getString(R.string.error_username_short)
                validationError = true
            }
            if (firstNameTxt.isEmpty()) {
                firstName.error = getString(R.string.error_firstname_empty)
                validationError = true
            }
            if (lastNameTxt.isEmpty()) {
                lastName.error = getString(R.string.error_lastname_empty)
                validationError = true
            }
            if (ageTxt.isEmpty()) {
                age.error = getString(R.string.error_age_empty)
                validationError = true
            }else if(ageTxt.toInt() < 0){
                age.error = getString(R.string.error_age_negative)
                validationError = true
            }

            if (!validationError){
                againBtn.visibility = View.VISIBLE
                textView.visibility = View.VISIBLE
                saveBtn.visibility = View.GONE
                clearBtn.visibility = View.GONE
                email.visibility = View.GONE
                userName.visibility = View.GONE
                firstName.visibility = View.GONE
                lastName.visibility = View.GONE
                age.visibility = View.GONE
                textView.text = buildString {
                    append("")
                    append("${getString(R.string.email)}: $emailTxt\n")
                    append("${getString(R.string.username)}: $userNameTxt\n")
                    append("${getString(R.string.first_name)} + ${getString(R.string.last_name)}: $firstNameTxt $lastNameTxt\n")
                    append("${getString(R.string.age)}: $ageTxt")
                }
            }

            againBtn.setOnClickListener {
                againBtn.visibility = View.GONE
                textView.visibility = View.GONE
                saveBtn.visibility = View.VISIBLE
                clearBtn.visibility = View.VISIBLE
                email.visibility = View.VISIBLE
                userName.visibility = View.VISIBLE
                firstName.visibility = View.VISIBLE
                lastName.visibility = View.VISIBLE
                age.visibility = View.VISIBLE
            }
        }

        clearBtn.setOnClickListener {
            email.setText("")
            userName.setText("")
            firstName.setText("")
            lastName.setText("")
            age.setText("")
        }

    }
}