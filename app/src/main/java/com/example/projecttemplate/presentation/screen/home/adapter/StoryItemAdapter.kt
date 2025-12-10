package com.example.projecttemplate.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.LayoutStoryItemsBinding
import com.example.projecttemplate.presentation.extensions.loadImage
import com.example.projecttemplate.presentation.screen.home.model.StoryModel


class StoryItemAdapter : ListAdapter<StoryModel, StoryItemAdapter.StoryItemViewHolder>(diffUtil) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryItemViewHolder {
        return StoryItemViewHolder(
            binding = LayoutStoryItemsBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: StoryItemViewHolder, position: Int) {
        holder.bind()
    }

    inner class StoryItemViewHolder(private val binding: LayoutStoryItemsBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val userItem = currentList[absoluteAdapterPosition]
            tvTitle.text = userItem.title
            imgBackground.loadImage(
                url = userItem.cover,
                placeholder = R.mipmap.default_picture,
                error = R.mipmap.default_picture
            )
        }
    }


    companion object {
        val diffUtil = object : DiffUtil.ItemCallback<StoryModel>() {
            override fun areItemsTheSame(
                oldItem: StoryModel,
                newItem: StoryModel
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: StoryModel,
                newItem: StoryModel
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}