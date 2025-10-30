package com.example.homework14.screen.my_orders.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homework14.OrderStatus
import com.example.homework14.R
import com.example.homework14.databinding.StatusButtonDefaultBinding

class TabsAdapter(private val category: List<OrderStatus>): RecyclerView.Adapter<TabsAdapter.TabsViewHolder>(){

    var statusOnClickListener : ((OrderStatus) -> Unit)? = null
    private var selectedStatus: OrderStatus = OrderStatus.PENDING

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

            if (tabs == selectedStatus){
                btnStatus.setBackgroundResource(R.drawable.details_button_shape_active)
                btnStatus.setTextColor(root.context.getColor( R.color.white))
            }else{
                btnStatus.setBackgroundResource(R.drawable.details_button_shape)
                btnStatus.setTextColor(root.context.getColor( R.color.black))
            }

            btnStatus.setOnClickListener {
                val previousSelected = selectedStatus
                selectedStatus = tabs

                notifyItemChanged(category.indexOf(previousSelected))
                notifyItemChanged(bindingAdapterPosition)
                statusOnClickListener?.invoke(tabs)
            }
        }
    }
}