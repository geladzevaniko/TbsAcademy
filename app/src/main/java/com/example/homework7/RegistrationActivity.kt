package com.example.homework7

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework7.databinding.ActivityRegistrationBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.android.material.snackbar.Snackbar

class RegistrationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistrationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registration)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityRegistrationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        listeners()

    }

    private fun listeners(){
        returnBackPage()
        openNextPageOfRegistration()
    }
    private fun returnBackPage(){
        binding.btnBack.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
    private fun openNextPageOfRegistration(){
        binding.btnNextPage.setOnClickListener {
            val email = binding.editTextRegisterEmail.text.toString()
            val password = binding.editTextRegisterPassword.text.toString()

            if (validation()){
                val intent = Intent(this, RegistrationFinalActivity::class.java).apply {
                    putExtra("EXTRA_EMAIL", email)
                    putExtra("EXTRA_PASSWORD", password)
                }
                startActivity(intent)
            }
        }
    }
    private fun validation() :Boolean = with(binding){
        return if (editTextRegisterEmail.text.toString().isNotEmpty() && editTextRegisterPassword.text.toString().isNotEmpty()){
            true
        }else{
            Snackbar.make(editTextRegisterPassword, getString(R.string.both_field_is_required), Snackbar.LENGTH_SHORT).show()
            false
        }
    }
}