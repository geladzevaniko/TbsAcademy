package com.example.projecttemplate.screen.payment.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.LayoutCardBinding
import com.example.projecttemplate.models.CardItem


class CardAdapter : ListAdapter<CardItem, CardAdapter.CardViewHolder>(diffUtil) {

    var cardLongPressListener : ((CardItem) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):CardViewHolder {
        return CardViewHolder(
            binding = LayoutCardBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.bind()
    }

    inner class CardViewHolder(private val binding: LayoutCardBinding) :
        RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val cardItem = currentList[absoluteAdapterPosition]
            tvCadrNumber.text = cardItem.cardNumber.chunked(4).joinToString(" ")
            tvCardHolderName.text = cardItem.holderName
            tvCardExpires.text = cardItem.expiry
            imgCard.load(cardItem.image){
                crossfade(true)
                placeholder(R.mipmap.default_card)
                error(R.mipmap.default_card)
            }

            itemView.setOnLongClickListener {
                cardLongPressListener?.invoke(cardItem)
                true
            }
        }
    }

    companion object{
        val diffUtil = object : DiffUtil.ItemCallback<CardItem>(){
            override fun areItemsTheSame(
                oldItem: CardItem,
                newItem: CardItem
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: CardItem,
                newItem: CardItem
            ): Boolean {
                return oldItem == newItem
            }

        }
    }
}