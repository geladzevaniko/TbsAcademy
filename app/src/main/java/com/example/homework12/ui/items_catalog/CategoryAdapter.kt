package com.example.homework12.ui.items_catalog

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homework12.databinding.CategoryButtonDefaultBinding
import com.example.homework12.models.CategoryItems


class CategoryAdapter(private val category: List<CategoryItems>) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {
    var onClick : ((CategoryItems) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = CategoryButtonDefaultBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val currentItem = category[position]
        holder.bind(currentItem)
    }

    override fun getItemCount() = category.size

    inner class CategoryViewHolder(private val binding: CategoryButtonDefaultBinding) :
        RecyclerView.ViewHolder(binding.root){
        fun bind(currentItem: CategoryItems) = with(binding){
            btnCategory.text = currentItem.btnTitle
            btnCategory.tag = currentItem.btnTag

            btnCategory.setOnClickListener {
                onClick?.invoke(currentItem)
                println(currentItem.btnTag)
            }
        }
    }
}