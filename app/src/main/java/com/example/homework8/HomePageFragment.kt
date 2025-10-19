package com.example.homework8

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.homework8.AddUserFragment.*
import com.example.homework8.databinding.FragmentHomePageBinding
import kotlin.random.Random

@Suppress("DEPRECATION")
class HomePageFragment : Fragment() {
    private var _binding: FragmentHomePageBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SharedViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomePageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUp()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    private fun setUp(){
        listeners()
        addUser()
        updateUser()
        deleteUser()
    }
    private fun listeners(){
        openAddUsersPage()
        getRandomUser()
    }

    private fun addUser() = with(viewModel){
        val user = arguments?.getParcelable<User>(Keys.USER_KEY)
        user?.let {
            userList.add(mutableListOf(user.firstName, user.lastName, user.age, user.email))
            binding.txtViewActiveUsers.text = "${userList.size}"
            operationSuccess()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun updateUser() = with(viewModel){
        val user = arguments?.getParcelable<User>(Keys.UPADATED_USER_KEY)
        user?.let {
            for (i in 0 until userList.size) {
                if (userList[i].contains(user.email)){
                    userList[i][0] = user.firstName
                    userList[i][1] = user.lastName
                    userList[i][2] = user.age
                    binding.txtViewResult.text = "${getString(R.string.user_after_update)} " +
                            "${user.firstName} ${user.lastName} ${user.age} ${user.email}"
                    binding.root.snackBar(getString(R.string.user_updated_successfully))
                    binding.txtViewActiveUsers.text = "${userList.size}"
                    operationSuccess()
                }
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun deleteUser() = with(viewModel){
        val deletedUserEmail = arguments?.getString(Keys.DELETED_USER_EMAIL)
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

    private fun openAddUsersPage(){
        binding.btnAddUser.setOnClickListener {
            val email = viewModel.userList.map { it.last() }.toTypedArray()
            val bundle = Bundle().apply {
                putStringArray(Keys.EXISTING_EMAILS, email)
            }
            findNavController().navigate(R.id.action_homePageFragment_to_addUserFragment, bundle)
        }
    }

    private fun getRandomUser() = with(viewModel){
        binding.btnUpdateUser.setOnClickListener {
            if (userList.isNotEmpty()) {
                val random = Random.nextInt(userList.size)
                val firstName = userList[random][0]
                val lastName = userList[random][1]
                val age = userList[random][2]
                val email = userList[random][3]

                val bundle = Bundle().apply {
                    putString(Keys.FIRST_NAME, firstName)
                    putString(Keys.LAST_NAME, lastName)
                    putString(Keys.AGE, age)
                    putString(Keys.EMAIL, email)
                    putBoolean(Keys.SHOW_BUTTONS, true)
                }
                findNavController().navigate(
                    R.id.action_homePageFragment_to_addUserFragment,
                    bundle
                )
            } else {
                binding.root.snackBar(message = getString(R.string.there_is_no_active_user))
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun operationSuccess() = with(binding) {
        txtViewOperationStatus.text =
            "${getString(R.string.operation_status)} ${getString(R.string.success)}"
        txtViewOperationStatus.setTextColor(resources.getColor(R.color.green))
    }

}