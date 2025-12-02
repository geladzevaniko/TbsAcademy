package com.example.projecttemplate.presentation.screen.security.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.LayoutNumpadButtonDrawableBinding
import com.example.projecttemplate.databinding.LayoutNumpadButtonNumberBinding
import com.example.projecttemplate.presentation.screen.security.model.NumpadItem
import coil.load
import com.example.projecttemplate.presentation.screen.security.model.NumpadType


class NumpadItemAdapter : ListAdapter<NumpadItem, RecyclerView.ViewHolder>(diffUtil) {

     var onClick: ((NumpadItem) -> Unit)? = null

    override fun getItemViewType(position: Int): Int {
        return when (currentList[position].type) {
            NumpadType.BUTTON -> NUMBER
            NumpadType.IMAGE_BUTTON -> DRAWABLE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            NUMBER -> NumpadNumberButtonViewHolder(
                binding = LayoutNumpadButtonNumberBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )

            else -> NumpadDrawableButtonViewHolder(
                binding = LayoutNumpadButtonDrawableBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when(holder){
            is NumpadNumberButtonViewHolder -> holder.bind()
            is NumpadDrawableButtonViewHolder -> holder.bind()
        }
    }

    inner class NumpadNumberButtonViewHolder(private val binding: LayoutNumpadButtonNumberBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val numpadItem = currentList[absoluteAdapterPosition]
            buttonNumber.text = numpadItem.text
            buttonNumber.setOnClickListener { onClick?.invoke(numpadItem) }
        }
    }

    inner class NumpadDrawableButtonViewHolder(private val binding: LayoutNumpadButtonDrawableBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val numpadItem = currentList[absoluteAdapterPosition]
            imageButtonDrawable.load(numpadItem.icon){}
            imageButtonDrawable.setOnClickListener { onClick?.invoke(numpadItem) }
        }
    }

    companion object {

        private const val NUMBER = 1
        private const val DRAWABLE = 2

        val diffUtil = object : DiffUtil.ItemCallback<NumpadItem>() {
            override fun areItemsTheSame(
                oldItem: NumpadItem,
                newItem: NumpadItem
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: NumpadItem,
                newItem: NumpadItem
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}