package com.example.quiz2

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quiz2.AddNewUserActivity.Keys
import com.example.quiz2.databinding.ActivityMainBinding
import androidx.appcompat.widget.SearchView


@Suppress("DEPRECATION")
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val userList = mutableListOf<User>()

    private var userId = 1
    @SuppressLint("SetTextI18n")
    private val addUserLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ){result ->
        if (result.resultCode == RESULT_OK){
            val user: User? = result.data?.getParcelableExtra(Keys.USER_KEY)

            user?.let {
                val userWithId = it.copy(id = userId)
                userList.add(userWithId)
                userId++
            }
        }
    }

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

        setUp()

    }

    private fun setUp(){
        listners()
        setupSearch()
    }

    private fun listners(){
        openAddUserPage()
    }

    private fun openAddUserPage(){
        binding.btnAddNewUser.setOnClickListener {
            val intent = Intent(this, AddNewUserActivity::class.java)
            addUserLauncher.launch(intent)
        }
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                val filteredIds = userList.filter { user ->
                    newText?.let { text ->
                        user.firstName.contains(text, ignoreCase = true) ||
                                user.lastName.contains(text, ignoreCase = true) ||
                                user.birthday.contains(text, ignoreCase = true)
                    } ?: false
                }.map { it.id }

                binding.txtViewResul.text = (if (filteredIds.isEmpty()) {
                    getString(R.string.user_not_found)
                } else {
                    "${getString(R.string.matched_user_id)} ${filteredIds.joinToString(", ")}"
                }) as CharSequence?

                return true
            }
        })
    }


}