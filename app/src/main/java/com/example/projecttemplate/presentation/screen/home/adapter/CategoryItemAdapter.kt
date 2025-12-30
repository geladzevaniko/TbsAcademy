package com.example.projecttemplate.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.LayoutCategoryItemBinding
import com.example.projecttemplate.presentation.screen.home.model.CategoryModel
import com.example.projecttemplate.presentation.screen.util.GenericDiffUtil

class CategoryItemAdapter : ListAdapter<CategoryModel, CategoryItemAdapter.CategoryViewHolder>(
    GenericDiffUtil<CategoryModel>{it.id}
) {
    var onClick : ((CategoryModel) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        return CategoryViewHolder(
            binding = LayoutCategoryItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind()
    }

    inner class CategoryViewHolder(private val binding: LayoutCategoryItemBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val categoryItem = currentList[absoluteAdapterPosition]
            tvCategoryTitle.text = "•".repeat(categoryItem.depth).plus(" ").plus(categoryItem.name)
            tvCategoryTitle.setOnClickListener {
                onClick?.invoke(categoryItem)
            }
        }
    }
}