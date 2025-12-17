package com.example.projecttemplate.presentation.screen.home.adpter

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.LayoutTasksItemBinding
import com.example.projecttemplate.presentation.screen.home.model.HabitModel
import androidx.core.graphics.toColorInt
import coil.load
import com.example.projecttemplate.R

class HabitItemAdapter : ListAdapter<HabitModel, HabitItemAdapter.HabitItemViewModel>(diffUtil) {

    var onClick : ((HabitModel) -> Unit)? = null
    var longPress : ((HabitModel) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitItemViewModel {
        return HabitItemViewModel(
            binding = LayoutTasksItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: HabitItemViewModel, position: Int) {
        holder.bind()
    }

    inner class HabitItemViewModel(private val binding: LayoutTasksItemBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val habitItem = currentList[absoluteAdapterPosition]
            tvTitleTask.text = habitItem.title
            tvStartData.text = habitItem.startDate
            viewTaskColor.backgroundTintList = ColorStateList.valueOf(habitItem.color.toColorInt())
            btnChecked.setOnClickListener {
                onClick?.invoke(habitItem)
            }
            if (habitItem.isActive){
                btnChecked.load(R.drawable.ic_checked_circle)
            }else{
                btnChecked.load(R.drawable.ic_unchecked_circle)
            }
            itemView.setOnLongClickListener {
                longPress?.invoke(habitItem)
                false
            }
        }
    }


    companion object {
        val diffUtil = object : DiffUtil.ItemCallback<HabitModel>() {
            override fun areItemsTheSame(
                oldItem: HabitModel,
                newItem: HabitModel
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: HabitModel,
                newItem: HabitModel
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}