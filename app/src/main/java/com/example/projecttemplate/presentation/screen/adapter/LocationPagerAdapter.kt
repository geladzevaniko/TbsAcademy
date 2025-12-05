package com.example.projecttemplate.presentation.screen.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.LayoutLocationItemsBinding
import com.example.projecttemplate.domain.model.GetLocation


class LocationItemAdapter : ListAdapter<GetLocation, LocationItemAdapter.LocationItemViewHolder>(diffUtil) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LocationItemViewHolder {
        return LocationItemViewHolder(
            binding = LayoutLocationItemsBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: LocationItemViewHolder, position: Int) {
        holder.bind()
    }

    inner class LocationItemViewHolder(private val binding: LayoutLocationItemsBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val userItem = currentList[absoluteAdapterPosition]
            tvTitle.text = userItem.title
            tvAltitude.text = userItem.altitudeM.toString()
            tvLocationName.text = userItem.location
            imgBackground.load(userItem.image){
                placeholder(R.mipmap.default_picture)
                error(R.mipmap.default_picture)
            }
            ratingBar.rating = userItem.stars.toFloat()
        }
    }


    companion object {
        val diffUtil = object : DiffUtil.ItemCallback<GetLocation>() {
            override fun areItemsTheSame(
                oldItem: GetLocation,
                newItem: GetLocation
            ): Boolean {
                return oldItem.title == newItem.title
            }

            override fun areContentsTheSame(
                oldItem: GetLocation,
                newItem: GetLocation
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}