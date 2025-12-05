package com.example.projecttemplate.presentation.screen.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.projecttemplate.R

import com.example.projecttemplate.data.local.entity.UsersEntity
import com.example.projecttemplate.databinding.LayoutUserItemBinding
import com.example.projecttemplate.presentation.screen.UsersModel

class UsersItemAdapter : ListAdapter<UsersModel, UsersItemAdapter.UsersItemViewHolder>(diffUtil) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UsersItemViewHolder {
        return UsersItemViewHolder(
            binding = LayoutUserItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: UsersItemViewHolder, position: Int) {
        holder.bind()
    }

    inner class UsersItemViewHolder(private val binding: LayoutUserItemBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val userItem = currentList[absoluteAdapterPosition]
            tvUserFullName.text = userItem.fullName
            tvUserEmail.text = userItem.email
            tvActivityStatus.text = userItem.lastActiveDescription
            imgProfilePicture.load(userItem.profileImageUrl){
                placeholder(R.drawable.ic_default_user_img)
                error(R.drawable.ic_default_user_img)
            }
        }
    }


    companion object {
        val diffUtil = object : DiffUtil.ItemCallback<UsersModel>() {
            override fun areItemsTheSame(
                oldItem: UsersModel,
                newItem: UsersModel
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: UsersModel,
                newItem: UsersModel
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}