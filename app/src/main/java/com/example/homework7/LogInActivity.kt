package com.example.homework7

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework7.databinding.ActivityLogInBinding
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
class LogInActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLogInBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_log_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityLogInBinding.inflate(layoutInflater)
        setContentView(binding.root)
        auth = Firebase.auth

        listeners()
    }


    private fun listeners(){
        returnBackPage()
        logIn()
    }

    private fun returnBackPage(){
        binding.btnBack.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    private fun validation() : Boolean = with(binding){
        return if(editTextEmail.text.toString().isNotEmpty() && editTextPassword.text.toString().isNotEmpty()){
            true
        }else{
            Snackbar.make(editTextEmail, getString(R.string.both_field_is_required), Snackbar.LENGTH_SHORT).show()
            false
        }
    }

    private fun logIn(){
        binding.btnLogin.setOnClickListener {
            if (validation()){
                val email = binding.editTextEmail.text.toString()
                val password = binding.editTextPassword.text.toString()

                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful){
                            val intent = Intent(this, MainActivity::class.java).apply {
                                putExtra("EXTRA_EMAIL", email)
                            }
                            startActivity(intent)
                            Toast.makeText(this, getString(R.string.log_in_completed_successfully), Toast.LENGTH_SHORT).show()
                        }else{
                            Snackbar.make(binding.editTextEmail, getString(R.string.email_or_password_is_incorrect), Snackbar.LENGTH_SHORT).show()
                        }
                    }
            }
        }
    }
}