package com.example.projecttemplate.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.LayoutCategoryItemBinding
import com.example.projecttemplate.presentation.screen.home.model.category.CategoryModel
import com.example.projecttemplate.presentation.util.GenericDiffUtil

class CategoryAdapter: ListAdapter<CategoryModel, CategoryAdapter.CategoryViewHolder>(
    GenericDiffUtil{it.title}
) {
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

    inner class CategoryViewHolder(private val binding : LayoutCategoryItemBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val categoryItem = currentList[absoluteAdapterPosition]
            tvCategoryTitle.text = categoryItem.title
            tvEventsQuantity.text = categoryItem.eventCount.toString()
        }
    }
}
