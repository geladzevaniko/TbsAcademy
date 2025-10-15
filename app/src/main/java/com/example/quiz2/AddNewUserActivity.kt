package com.example.quiz2

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quiz2.databinding.ActivityAddNewUserBinding

class AddNewUserActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddNewUserBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_new_user)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityAddNewUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setUp()
    }

    private fun setUp(){
        listeners()
    }

    private fun listeners(){
        addUser()
    }

    private fun addUser() = with(binding){
        btnAddUser.setOnClickListener {
            val user = getUserValues()
            if (validation()) {
                val intent = Intent()
                intent.putExtra(Keys.USER_KEY, user)
                setResult(RESULT_OK, intent)
                finish()
            }
        }
    }

    private fun validation(): Boolean = with(binding) {
        val user = getUserValues()
        return if (user.firstName.isEmpty() || user.lastName.isEmpty() || user.birthday.isEmpty() || user.address.isEmpty() || user.email.isEmpty()) {
            root.snackBar(message = getString(R.string.all_field_must_filled))
            false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(user.email).matches()) {
            root.snackBar(message = getString(R.string.email_is_not_valid))
            false
        } else {
            true
        }
    }
    private fun getUserValues(): User = with(binding) {
        User(
            id = 0,
            firstName = editTxtFirstName.text.toString(),
            lastName = editTxtLastName.text.toString(),
            birthday = editTxtBirthday.text.toString(),
            address = editTxtAddress.text.toString(),
            email = editTxtEmail.text.toString()
        )
    }
    class Keys{
        companion object{
            const val USER_KEY = "user_key"
        }
    }
}
