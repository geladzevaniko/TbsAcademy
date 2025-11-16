package com.example.projecttemplate.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.CircleCropTransformation
import com.example.projecttemplate.R
import com.example.projecttemplate.data.remote.users.models.UsersDto
import com.example.projecttemplate.databinding.LayoutUserItemBinding

class UserItemAdapter : ListAdapter<UsersDto, UserItemAdapter.UsersItemViewHolder>(diffUtil) {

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
            tvFirstNameText.text = userItem.firstName
            tvLastNameText.text = userItem.lastName
            tvUserEmailText.text = userItem.email
            imgUserProfile.load(userItem.avatar){
                crossfade(true)
                transformations(CircleCropTransformation())
                placeholder(R.drawable.ic_default_user_img)
                error(R.drawable.ic_default_user_img)
            }
        }
    }


    companion object{
        val diffUtil = object : DiffUtil.ItemCallback<UsersDto>(){
            override fun areItemsTheSame(
                oldItem: UsersDto,
                newItem: UsersDto
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: UsersDto,
                newItem: UsersDto
            ): Boolean {
                return oldItem == newItem
            }

        }
    }
}