package com.example.projecttemplate.screen.active_my_orders.adapter

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.LayoutActiveOrdersBinding
import com.example.projecttemplate.databinding.LayoutCompletedOrdersBinding
import com.example.projecttemplate.models.OrderItem
import com.example.projecttemplate.models.OrderStatus

class OrderItemsAdapter : ListAdapter<OrderItem, RecyclerView.ViewHolder>(diffUtil) {

    var reviewClickListener: ((OrderItem) -> Unit)? = null

    override fun getItemViewType(position: Int): Int {
        return when(currentList[position].status){
            OrderStatus.ACTIVE -> ACTIVE
            OrderStatus.COMPLETED -> COMPLETED
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when(viewType){
            ACTIVE -> OrderActiveViewHolder(
                binding = LayoutActiveOrdersBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
            else -> OrderCompletedViewHolder(
                binding = LayoutCompletedOrdersBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when(holder){
            is OrderActiveViewHolder -> holder.bind()
            is OrderCompletedViewHolder -> holder.bind()
        }
    }

    inner class OrderActiveViewHolder(private val binding: LayoutActiveOrdersBinding) :
        RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val orderItem = currentList[absoluteAdapterPosition]
            imgProduct.setImageResource(orderItem.image)
            tvTitle.text = orderItem.title
            tvQtyNumber.text = orderItem.quantity.toString()
            colorName.text = orderItem.colorName
            val colorInt = ContextCompat.getColor(root.context, orderItem.color)
            ViewCompat.setBackgroundTintList(colorCircle, ColorStateList.valueOf(colorInt))
            tvPrice.text = orderItem.price.toString()
        }
    }

    inner class OrderCompletedViewHolder(private val binding: LayoutCompletedOrdersBinding) :
        RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val orderItem = currentList[absoluteAdapterPosition]
            imgProduct.setImageResource(orderItem.image)
            tvTitle.text = orderItem.title
            tvQtyNumber.text = orderItem.quantity.toString()
            colorName.text = orderItem.colorName
            val colorInt = ContextCompat.getColor(root.context, orderItem.color)
            ViewCompat.setBackgroundTintList(colorCircle, ColorStateList.valueOf(colorInt))
            tvPrice.text = orderItem.price.toString()

            btnReview.setOnClickListener {
                reviewClickListener?.invoke(orderItem)
            }
        }
    }

    companion object{

        private const val ACTIVE = 1
        private const val COMPLETED = 2

        val diffUtil = object : DiffUtil.ItemCallback<OrderItem>(){
            override fun areItemsTheSame(
                oldItem: OrderItem,
                newItem: OrderItem
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: OrderItem,
                newItem: OrderItem
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}