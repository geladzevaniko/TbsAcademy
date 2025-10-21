package com.example.homework8.ui.home_page

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework8.ui.base.BaseFragment
import com.example.homework8.R
import com.example.homework8.model.User
import com.example.homework8.databinding.FragmentHomePageBinding
import com.example.homework8.extentions.snackBar
import com.example.homework8.ui.user_add_update.AddUserFragment.*
import com.example.homework8.view_model.SharedViewModel


@Suppress("DEPRECATION")
class HomePageFragment : BaseFragment<FragmentHomePageBinding>(
    bindingInflater= FragmentHomePageBinding::inflate) {

    private val viewModel: SharedViewModel by activityViewModels()
    private lateinit var adapter: UserAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }
    override fun bind(){
        listeners()
        addUser()
        updateUser()
        deleteUser()
        drawUserItems()
    }
    override fun listeners(){
        openAddUsersPage()
    }
    @SuppressLint("SetTextI18n")
    private fun addUser() = with(viewModel){
        val user = arguments?.getParcelable<User>(Keys.Companion.USER_KEY)
        user?.let {
            userList.add(user)
            updateUsersQuantity()
            operationSuccess()
        }
    }

    private fun updateUser() = with(viewModel){
        val user = arguments?.getParcelable<User>(Keys.UPADATED_USER_KEY)
        user?.let {
            for (i in 0 until userList.size) {
                if (userList[i].email.contains(user.email)){
                    userList[i] = user
                    binding.root.snackBar(getString(R.string.user_updated_successfully))
                    updateUsersQuantity()
                    operationSuccess()
                }
            }
        }
    }

    private fun deleteUser() = with(viewModel){
        val deletedUserEmail = arguments?.getString(Keys.Companion.DELETED_USER_EMAIL)
        deletedUserEmail?.let {
            for (i in 0 until userList.size) {
                if (userList[i].email.contains(deletedUserEmail)) {
                    userList.removeAt(i)
                    binding.root.snackBar(getString(R.string.user_deleted_successfully))
                    deletedUsersQuantity++
                    updateUsersQuantity()
                    operationSuccess()
                    break
                }
            }
        }
    }

    private fun openAddUsersPage(){
        binding.btnAddUser.setOnClickListener {
            val email = viewModel.userList.map { it.email }.toTypedArray()
            val bundle = Bundle().apply {
                putStringArray(Keys.Companion.EXISTING_EMAILS, email)
            }
            parentFragmentManager.setFragmentResult(Keys.RESULT_EMAIL, bundle)
            findNavController().navigate(R.id.action_homePageFragment_to_addUserFragment)
        }
    }

    private fun drawUserItems() {
        adapter = UserAdapter(requireContext(), viewModel.userList)
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        adapter.onUserLongPress = { selectedUser ->
            val bundle = Bundle().apply {
                putParcelable(Keys.UPDATE_USER, selectedUser)
            }
            findNavController().navigate(R.id.action_homePageFragment_to_addUserFragment, bundle)
        }
    }

    @SuppressLint("SetTextI18n")
    private fun updateUsersQuantity() =with(viewModel) {
        binding.txtViewActiveUsers.text = "${getString(R.string.active_users)} ${userList.size}"
        binding.txtViewDeletedUsers.text = "${getString(R.string.deleted_users)} $deletedUsersQuantity"
    }

    @SuppressLint("SetTextI18n")
    private fun operationSuccess() = with(binding) {
        txtViewOperationStatus.text =
            "${getString(R.string.operation_status)} ${getString(R.string.success)}"
        txtViewOperationStatus.setTextColor(resources.getColor(R.color.green))
    }

}