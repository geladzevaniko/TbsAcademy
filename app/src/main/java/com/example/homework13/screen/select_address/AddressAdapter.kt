package com.example.homework13.screen.select_address

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework13.databinding.AddresItemLayoutBinding
import com.example.homework13.databinding.AddressItemSelectedLayoutBinding
import com.example.homework13.models.AddressItem

class AddressAdapter : ListAdapter<AddressItem, RecyclerView.ViewHolder>(diffUtil) {

    var itemSetOnLongClickListener: ((AddressItem) -> Unit)? = null
    var radioSetOnClickListener: ((AddressItem) -> Unit)? = null
    var editSetOnClickListener: ((AddressItem) -> Unit)? = null


    override fun getItemViewType(position: Int): Int {
        return when (currentList[position].isSelected) {
            false -> UNSELECTED
            true -> SELECTED
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            SELECTED -> SelectedAddressViewHolder(
                binding = AddressItemSelectedLayoutBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )

            else -> {
                AddressViewHolder(
                    binding = AddresItemLayoutBinding.inflate(
                        LayoutInflater.from(parent.context),
                        parent,
                        false
                    )
                )
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is AddressViewHolder -> holder.bind()
            is SelectedAddressViewHolder -> holder.bind()
        }
    }

    inner class SelectedAddressViewHolder(private val binding: AddressItemSelectedLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val addressItems = currentList[bindingAdapterPosition]
            tvLocationName.text = addressItems.title
            tvAddress.text = addressItems.address

            itemView.setOnLongClickListener {
                itemSetOnLongClickListener?.invoke(addressItems)
                false
            }

            btnEdit.setOnClickListener {
                editSetOnClickListener?.invoke(addressItems)
            }
        }
    }

    inner class AddressViewHolder(private val binding: AddresItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val addressItems = currentList[bindingAdapterPosition]
            tvLocationName.text = addressItems.title
            tvAddress.text = addressItems.address

            itemView.setOnLongClickListener {
                itemSetOnLongClickListener?.invoke(addressItems)
                false
            }

            btnRadioSelect.setOnClickListener {
                radioSetOnClickListener?.invoke(addressItems)
            }

            btnRadioSelect.isChecked = addressItems.isSelected
        }
    }

    companion object {
        private const val UNSELECTED = 0
        private const val SELECTED = 1

        private val diffUtil = object : DiffUtil.ItemCallback<AddressItem>() {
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
    }
}