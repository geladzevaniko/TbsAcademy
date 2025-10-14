package com.example.homework8

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework8.AddUserActivity.Keys
import com.example.homework8.databinding.ActivityMainBinding
import kotlin.random.Random

@Suppress("DEPRECATION")
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val userList = mutableListOf<MutableList<String>>()
    private var deletedUsersQuantity = 0
    @SuppressLint("SetTextI18n")
    private val addUserLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ){result ->
        if (result.resultCode == RESULT_OK){
            val user: User? = result.data?.getParcelableExtra(Keys.USER_KEY)
            val updatedUser: User? = result.data?.getParcelableExtra(Keys.UPADATED_USER_KEY)
            val deletedUserEmail: String? = result.data?.getStringExtra(Keys.DELETED_USER_EMAIL)

            user?.let {
                userList.add(mutableListOf(user.firstName, user.lastName, user.age, user.email))
                binding.txtViewActiveUsers.text = "${getString(R.string.active_users)} ${userList.size}"
                binding.root.snackBar(getString(R.string.user_added_successfully))
                operationSuccess()
            }

            updatedUser?.let {
                for (i in 0 until userList.size) {
                    userList[i][0] = updatedUser.firstName
                    userList[i][1] = updatedUser.lastName
                    userList[i][2] = updatedUser.age
                    binding.txtViewResult.text = "${getString(R.string.user_after_update)} " +
                            "${updatedUser.firstName} ${updatedUser.lastName} ${updatedUser.age} ${updatedUser.email}"
                    binding.root.snackBar(getString(R.string.user_updated_successfully))
                    operationSuccess()
                }
            }

            deletedUserEmail?.let {
                for (i in 0 until userList.size) {
                    if (userList[i].contains(deletedUserEmail)) {
                        userList.removeAt(i)
                        binding.root.snackBar(getString(R.string.user_deleted_successfully))
                        deletedUsersQuantity++
                        binding.txtViewActiveUsers.text = "${getString(R.string.active_users)} ${userList.size}"
                        binding.txtViewDeletedUsers.text = "${getString(R.string.deleted_users)} $deletedUsersQuantity"
                        operationSuccess()
                        break
                    }
                }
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
    private fun setUp() = with(binding){
        listeners()
    }

    private fun listeners(){
        openAddUsersPage()
        openUserUpdatePage()
    }

    private fun openAddUsersPage(){
        binding.btnAddUser.setOnClickListener {
            val intent = Intent(this, AddUserActivity::class.java)
            val email = userList.map { it.last() }.toTypedArray()
            intent.putExtra(Keys.EXISTING_EMAILS, email)
            addUserLauncher.launch(intent)
        }
    }

    private fun openUserUpdatePage(){
        binding.btnUpdateUser.setOnClickListener {
            getRandomUser()
        }
    }

    private fun getRandomUser() = with(binding){
        if(userList.isNotEmpty()) {
            val random = Random.nextInt(userList.size)
            val firstName = userList[random][0]
            val lastName = userList[random][1]
            val age = userList[random][2]
            val email = userList[random][3]

            val intent = Intent(this@MainActivity, AddUserActivity::class.java)
            intent.putExtra(Keys.FIRST_NAME, firstName)
            intent.putExtra(Keys.LAST_NAME, lastName)
            intent.putExtra(Keys.AGE, age)
            intent.putExtra(Keys.EMAIL, email)
            intent.putExtra(Keys.SHOW_BUTTONS, true)
            addUserLauncher.launch(intent)
        }else{
            root.snackBar(message = getString(R.string.there_is_no_active_user))
        }
    }

    @SuppressLint("SetTextI18n")
    private fun operationSuccess() = with(binding) {
        txtViewOperationStatus.text =
            "${getString(R.string.operation_status)} ${getString(R.string.success)}"
        txtViewOperationStatus.setTextColor(resources.getColor(R.color.green, theme))
    }
}