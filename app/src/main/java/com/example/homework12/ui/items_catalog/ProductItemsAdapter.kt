package com.example.homework12.ui.items_catalog

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework12.databinding.ItemsLayoutBinding
import com.example.homework12.models.ProductItems

class ProductItemsAdapter : ListAdapter<ProductItems, ProductItemsAdapter.ProductsViewHolder>(
    object : DiffUtil.ItemCallback<ProductItems>() {
        override fun areItemsTheSame(
            oldItem: ProductItems,
            newItem: ProductItems
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: ProductItems,
            newItem: ProductItems
        ): Boolean {
            return oldItem == newItem
        }
    }
){


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductsViewHolder {
        val binding = ItemsLayoutBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductsViewHolder, position: Int) {
        holder.bind()
    }

    inner class ProductsViewHolder(private val binding: ItemsLayoutBinding) :
        RecyclerView.ViewHolder(binding.root){

        fun bind() = with(binding){
            val productItem = currentList[adapterPosition]
            imgOutfit.setImageResource(productItem.image)
            tvTitle.text = productItem.title
            tvPrice.text = "\$ ${productItem.price}"
        }
    }
}