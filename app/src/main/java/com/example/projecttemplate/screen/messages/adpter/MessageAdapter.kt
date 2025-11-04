package com.example.projecttemplate.screen.messages.adpter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.LayoutReciveMessageBinding
import com.example.projecttemplate.databinding.LayoutSendMessageBinding
import com.example.projecttemplate.extensions.toFormattedDate
import com.example.projecttemplate.models.MessageItem
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class MessageAdapter : ListAdapter<MessageItem, RecyclerView.ViewHolder>(diffUtil){

    override fun getItemViewType(position: Int): Int {
        return if (currentList[position].size % 2 == 0) SEND else RECEIVE
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when(viewType){
            SEND -> SendMessageViewHolder(
                binding = LayoutSendMessageBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
            else -> ReceiveMessageViewHolder(
                binding =  LayoutReciveMessageBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when(holder){
            is SendMessageViewHolder -> holder.bind()
            is ReceiveMessageViewHolder -> holder.bind()
        }
    }

    inner class SendMessageViewHolder(private val binding: LayoutSendMessageBinding):
        RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val messageItem = currentList[absoluteAdapterPosition]
            tvMessage.text = messageItem.messageText
            tvMessageTime.text = messageItem.sentTime.toFormattedDate()
        }
    }

    inner class ReceiveMessageViewHolder(private val binding: LayoutReciveMessageBinding):
        RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val messageItem = currentList[absoluteAdapterPosition]
            tvMessage.text = messageItem.messageText
            tvMessageTime.text = messageItem.sentTime.toFormattedDate()
        }
    }

    companion object{

        private const val SEND = 0
        private const val RECEIVE = 1

        val diffUtil = object : DiffUtil.ItemCallback<MessageItem>(){
            override fun areItemsTheSame(
                oldItem: MessageItem,
                newItem: MessageItem
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: MessageItem,
                newItem: MessageItem
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}