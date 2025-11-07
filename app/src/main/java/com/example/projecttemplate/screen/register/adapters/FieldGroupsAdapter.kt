package com.example.projecttemplate.screen.register.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.LayoutFieldGroupBinding
import com.example.projecttemplate.models.FieldItems

class FieldGroupsAdapter : ListAdapter<List<FieldItems>, FieldGroupsAdapter.FieldGroupViewHolder>(diffUtil){


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FieldGroupViewHolder {
        return FieldGroupViewHolder(
            binding = LayoutFieldGroupBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: FieldGroupViewHolder, position: Int) {
        holder.bind()
    }


    inner class FieldGroupViewHolder(private val binding: LayoutFieldGroupBinding) :
        RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val groupItem = currentList[absoluteAdapterPosition]
            val fieldAdapter = FieldItemAdapter()
            fieldsRecycler.apply {
                layoutManager = LinearLayoutManager(root.context)
                adapter = fieldAdapter
                setHasFixedSize(false)
                isNestedScrollingEnabled = false
            }
            fieldAdapter.submitList(groupItem)
        }
    }

    companion object{
        val diffUtil = object : DiffUtil.ItemCallback<List<FieldItems>>(){
            override fun areItemsTheSame(
                oldItem: List<FieldItems>,
                newItem: List<FieldItems>
            ): Boolean {
                return oldItem.map { it.fieldId } == newItem.map { it.fieldId }
            }

            override fun areContentsTheSame(
                oldItem: List<FieldItems>,
                newItem: List<FieldItems>
            ): Boolean {
                return oldItem == newItem
            }

        }
    }
}