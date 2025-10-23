package com.example.homework12.ui.items_catalog

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homework12.databinding.ItemsLayoutBinding
import com.example.homework12.models.ProductItems

class ProductItemsAdapter(private val products : List<ProductItems>):
    RecyclerView.Adapter<ProductItemsAdapter.ProductsViewHolder>() {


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

    override fun getItemCount() = products.size

    inner class ProductsViewHolder(private val binding: ItemsLayoutBinding) :
        RecyclerView.ViewHolder(binding.root){

        fun bind() = with(binding){
            val productItem = products[adapterPosition]
            imgOutfit.setImageResource(productItem.image)
            tvTitle.text = productItem.title
            tvPrice.text = "\$ ${productItem.price}"
        }
    }
}