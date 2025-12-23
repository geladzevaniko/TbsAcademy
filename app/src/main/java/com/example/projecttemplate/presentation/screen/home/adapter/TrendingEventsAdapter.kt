package com.example.projecttemplate.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.LayoutTrendingEventsBinding
import com.example.projecttemplate.presentation.screen.home.model.event.EventModel
import com.example.projecttemplate.presentation.util.GenericDiffUtil

class TrendingEventsAdapter : ListAdapter<EventModel, TrendingEventsAdapter.EventViewHolder>(
    GenericDiffUtil{ it.id }
) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        return EventViewHolder(
            binding = LayoutTrendingEventsBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind()
    }

    inner class EventViewHolder(private val binding : LayoutTrendingEventsBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val eventItem = currentList[absoluteAdapterPosition]
            tvEventTitle.text = eventItem.title
            tvData.text = eventItem.month.plus("-").plus(eventItem.day).plus("-").plus(eventItem.year)
        }
    }
}
