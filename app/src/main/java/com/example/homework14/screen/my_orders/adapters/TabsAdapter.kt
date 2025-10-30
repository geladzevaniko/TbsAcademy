package com.example.homework14.screen.my_orders.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homework14.OrderStatus
import com.example.homework14.databinding.StatusButtonDefaultBinding

class TabsAdapter(private val category: List<OrderStatus>): RecyclerView.Adapter<TabsAdapter.TabsViewHolder>(){

    var statusOnClickListener : ((OrderStatus) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TabsViewHolder {
        return TabsViewHolder(
            binding = StatusButtonDefaultBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: TabsViewHolder, position: Int) {
        holder.bind()
    }

    override fun getItemCount() = category.size

    inner class TabsViewHolder(private val binding: StatusButtonDefaultBinding):
        RecyclerView.ViewHolder(binding.root){

        fun bind() = with(binding){
            val tabs = category[bindingAdapterPosition]
            btnStatus.text = tabs.name.lowercase().replaceFirstChar { it.uppercase() }

            btnStatus.setOnClickListener {
                statusOnClickListener?.invoke(tabs)
            }
        }
    }
}