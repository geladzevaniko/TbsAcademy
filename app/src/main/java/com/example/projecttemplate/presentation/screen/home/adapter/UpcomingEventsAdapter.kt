package com.example.projecttemplate.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.LayoutEventItemBinding
import com.example.projecttemplate.presentation.screen.home.model.event.EventModel
import com.example.projecttemplate.presentation.util.GenericDiffUtil

class UpcomingEventsAdapter : ListAdapter<EventModel, UpcomingEventsAdapter.EventViewHolder>(
    GenericDiffUtil{it.id}
) {

    var onClick : ((id: Int) -> Unit)? = null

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
            tvMonth.text = eventItem.month
            tvDay.text = eventItem.day
            tvBtnViewDetails.setOnClickListener {
                onClick?.invoke(eventItem.id)
            }
        }
    }

}