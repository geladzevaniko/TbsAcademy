package com.example.homework7

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework7.databinding.ActivityRegistrationBinding
import com.example.homework7.databinding.ActivityRegistrationFinalBinding
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class RegistrationFinalActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistrationFinalBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registration_final)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityRegistrationFinalBinding.inflate(layoutInflater)
        setContentView(binding.root)
        auth = Firebase.auth

        listeners()

    }
    private fun listeners(){
        returnBackPage()
        sighnUp()
    }
    private fun returnBackPage(){
        binding.btnBack.setOnClickListener {
            val intent = Intent(this, RegistrationActivity::class.java)
            startActivity(intent)
        }
    }

    private fun sighnUp() = with(binding){
        btnSighnUp.setOnClickListener {
            val email = intent.getStringExtra("EXTRA_EMAIL")!!
            val password = intent.getStringExtra("EXTRA_PASSWORD")!!
            val intent = Intent(this@RegistrationFinalActivity, LogInActivity::class.java)


            if(editTextUserName.text.toString().isNotEmpty()){
                auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener{ task ->
                        if (task.isSuccessful) {
                            Toast.makeText(this@RegistrationFinalActivity, getString(R.string.registration_completed_successfully), Toast.LENGTH_SHORT).show()
                            startActivity(intent)
                        } else {
                            Snackbar.make(editTextUserName, getString(R.string.registration_failed), Snackbar.LENGTH_SHORT).show()
                        }
                    }
            }else{
                Snackbar.make(editTextUserName, getString(R.string.this_field_is_required), Snackbar.LENGTH_SHORT).show()
            }
        }
    }
}