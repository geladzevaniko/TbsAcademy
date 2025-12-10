package com.example.projecttemplate.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.LayoutPostItmeBinding
import com.example.projecttemplate.presentation.extensions.hide
import com.example.projecttemplate.presentation.extensions.loadImage
import com.example.projecttemplate.presentation.extensions.show
import com.example.projecttemplate.presentation.screen.home.model.PostModel

class PostItemAdapter: ListAdapter<PostModel, PostItemAdapter.PostItemViewHolder>(diffUtil) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostItemViewHolder {
        return PostItemViewHolder(
            binding = LayoutPostItmeBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: PostItemViewHolder, position: Int) {
        holder.bind()
    }

    inner class PostItemViewHolder(private val binding: LayoutPostItmeBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val imagesAdapter : ImagesAdapter by lazy { ImagesAdapter() }
            val userItem = currentList[absoluteAdapterPosition]

            tvPostTitle.text = userItem.postDesc
            tvUserFullName.text = userItem.firstName.plus(" ").plus(userItem.lastName)
            tvPostDate.text = userItem.postDate.toString()
            tvLikeQuantity.text = userItem.likesCount.toString().plus(" ").plus("Likes")
            tvCommentQuantity.text = userItem.commentsCount.toString().plus(" ").plus("Comments")
            imgUserAvatar.loadImage(
                userItem.avatar,
                R.mipmap.default_picture,
                R.mipmap.default_picture,
            )

            recyclerPostImg.adapter = imagesAdapter

            when(userItem.images.size){
                0 -> recyclerPostImg.hide()
                1 -> {
                    recyclerPostImg.show()
                    recyclerPostImg.layoutManager = GridLayoutManager(itemView.context, 1)
                }
                2 -> {
                    recyclerPostImg.show()
                    recyclerPostImg.layoutManager = GridLayoutManager(itemView.context, 2)
                }
                else -> {
                    recyclerPostImg.show()
                    recyclerPostImg.layoutManager = GridLayoutManager(itemView.context, 3)
                }
            }
            imagesAdapter.submitList(userItem.images.take(3))

        }
    }


    companion object {
        val diffUtil = object : DiffUtil.ItemCallback<PostModel>() {
            override fun areItemsTheSame(
                oldItem: PostModel,
                newItem: PostModel
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: PostModel,
                newItem: PostModel
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}