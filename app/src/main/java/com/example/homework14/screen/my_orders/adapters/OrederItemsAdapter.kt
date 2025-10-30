package com.example.homework14.screen.my_orders.adapters

import android.icu.text.SimpleDateFormat
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework14.OrderStatus
import com.example.homework14.R
import com.example.homework14.databinding.OrderStatusCanceledLayoutBinding
import com.example.homework14.databinding.OrderStatusDeliveredLayoutBinding
import com.example.homework14.databinding.OrderStatusPendingLayoutBinding
import com.example.homework14.models.OrderItem
import java.sql.Date
import java.util.Locale


class OrderItemsAdapter : ListAdapter<OrderItem, RecyclerView.ViewHolder>(diffUtil) {

    var detailsOnClickListener : ((OrderItem) -> Unit)? = null

    override fun getItemViewType(position: Int): Int {
        return when(currentList[position].status){
            OrderStatus.PENDING -> PENDING
            OrderStatus.DELIVERED -> DELIVERED
            OrderStatus.CANCELED -> CANCELED
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when(viewType){
            PENDING -> OrderPaddingViewHolder(
                binding = OrderStatusPendingLayoutBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
            DELIVERED -> OrderDeliveredViewHolder(
                binding = OrderStatusDeliveredLayoutBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
            else -> OrderCanceledViewHolder(
                binding = OrderStatusCanceledLayoutBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when(holder){
            is OrderPaddingViewHolder -> holder.bind()
            is OrderDeliveredViewHolder -> holder.bind()
            is OrderCanceledViewHolder -> holder.bind()
        }
    }

    inner class OrderPaddingViewHolder(private val binding: OrderStatusPendingLayoutBinding) :
        RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val orderItem = currentList[absoluteAdapterPosition]
            val formattedDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                .format(Date(orderItem.data))
            tvOrderNumber.text = orderItem.id.toString()
            tvOrderDate.text = formattedDate
            tvTrackingNumber.text = root.context.getString(R.string.ik).plus(orderItem.trackingNumber)
            tvQuantityNumber.text = orderItem.quantity.toString()
            tvSubtotalNumber.text = root.context.getString(R.string.price).plus(orderItem.subTotal)
            tvStatus.text = OrderStatus.PENDING.name

            btnDetails.setOnClickListener {
                detailsOnClickListener?.invoke(orderItem)
            }
        }
    }

    inner class OrderDeliveredViewHolder(private val binding: OrderStatusDeliveredLayoutBinding) :
        RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val orderItem = currentList[absoluteAdapterPosition]
            val formattedDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                .format(Date(orderItem.data))
            tvOrderNumber.text = orderItem.id.toString()
            tvOrderDate.text = formattedDate
            tvTrackingNumber.text = root.context.getString(R.string.ik).plus(orderItem.trackingNumber)
            tvQuantityNumber.text = orderItem.quantity.toString()
            tvSubtotalNumber.text = root.context.getString(R.string.price).plus(orderItem.subTotal)
            tvStatus.text = OrderStatus.DELIVERED.name

            btnDetails.setOnClickListener {
                detailsOnClickListener?.invoke(orderItem)
            }
        }
    }

    inner class OrderCanceledViewHolder(private val binding: OrderStatusCanceledLayoutBinding) :
        RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val orderItem = currentList[absoluteAdapterPosition]
            val formattedDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                .format(Date(orderItem.data))
            tvOrderNumber.text = orderItem.id.toString()
            tvOrderDate.text = formattedDate
            tvTrackingNumber.text = root.context.getString(R.string.ik).plus(orderItem.trackingNumber)
            tvQuantityNumber.text = orderItem.quantity.toString()
            tvSubtotalNumber.text = root.context.getString(R.string.price).plus(orderItem.subTotal)
            tvStatus.text = OrderStatus.CANCELED.name

            btnDetails.setOnClickListener {
                detailsOnClickListener?.invoke(orderItem)
            }
        }
    }


    companion object{

        private const val PENDING = 1
        private const val DELIVERED = 2
        private const val CANCELED = 3

        var diffUtil = object : DiffUtil.ItemCallback<OrderItem>(){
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