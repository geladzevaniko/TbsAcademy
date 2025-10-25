package com.example.homework13.screen.select_address

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework13.databinding.AddresItemLayoutBinding
import com.example.homework13.models.AddressItem

class AddressAdapter : ListAdapter<AddressItem, AddressAdapter.AddressViewHolder>(
    object : DiffUtil.ItemCallback<AddressItem>(){

        override fun areItemsTheSame(
            oldItem: AddressItem,
            newItem: AddressItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: AddressItem,
            newItem: AddressItem
        ): Boolean {
            return oldItem == newItem
        }
    }
){

    var editBtnOnClickListener : ((AddressItem) -> Unit)? = null
    var itemSetOnLongClickListener : ((AddressItem) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddressViewHolder {
        val binding = AddresItemLayoutBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AddressViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AddressViewHolder, position: Int) {
        holder.bind()
    }

    inner class AddressViewHolder(private val binding: AddresItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val addressItems = currentList[bindingAdapterPosition]
            tvLocationName.text = addressItems.title
            tvAddress.text = addressItems.address

            btnRadioSelect.setOnClickListener {
                btnEdit.visibility = View.VISIBLE
            }

            btnEdit.setOnClickListener {
                editBtnOnClickListener?.invoke(addressItems)
            }

            itemView.setOnLongClickListener {
                itemSetOnLongClickListener?.invoke(addressItems)
                false
            }
        }
    }
}