package com.example.projecttemplate.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.LayoutEventItemBinding
import com.example.projecttemplate.presentation.screen.home.model.EventModel

class UpcomingEventsAdapter : ListAdapter<EventModel, UpcomingEventsAdapter.EventViewHolder>(diffUtil) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        return EventViewHolder(
            binding = LayoutEventItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind()
    }


    inner class EventViewHolder(private val binding : LayoutEventItemBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val eventItem = currentList[absoluteAdapterPosition]
            tvEventTitle.text = eventItem.title
            tvStartTime.text = eventItem.startsAt
            tvEndTime.text = eventItem.endsAt
            tvLocation.text = eventItem.location
            tvDescription.text = eventItem.description
            tvRegisteredQuantity.text = eventItem.totalRegistered.toString()
            tvLeftSpotQuantity.text = eventItem.spotsLeft.toString()
        }
    }


    companion object {
        val diffUtil = object : DiffUtil.ItemCallback<EventModel>() {
            override fun areItemsTheSame(
                oldItem: EventModel,
                newItem: EventModel
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: EventModel,
                newItem: EventModel
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}