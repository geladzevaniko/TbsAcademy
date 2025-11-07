package com.example.projecttemplate.screen.register.adapters

import android.R
import android.text.InputType
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.databinding.LayoutFieldBinding
import com.example.projecttemplate.models.FieldItems

class FieldItemAdapter : ListAdapter<FieldItems, FieldItemAdapter.FieldViewHolder> (diffUtil) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FieldViewHolder {
        return FieldViewHolder(
            binding = LayoutFieldBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: FieldViewHolder, position: Int) {
        holder.bind()
    }


    inner class FieldViewHolder(val binding: LayoutFieldBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind() = with(binding) {
            val fieldItem = currentList[absoluteAdapterPosition]

            when (fieldItem.fieldType) {
                "input" -> {
                    input.visibility = View.VISIBLE
                    dropdownField.visibility = View.GONE

                    input.hint = if (fieldItem.required)
                        "${fieldItem.hint} *"
                    else
                        fieldItem.hint

                    input.inputType = when (fieldItem.keyboard) {
                        "number" -> InputType.TYPE_CLASS_NUMBER
                        else -> InputType.TYPE_CLASS_TEXT
                    }
                }

                "chooser" -> {
                    input.visibility = View.GONE
                    dropdownField.visibility = View.VISIBLE

                    dropdownField.hint = if (fieldItem.required)
                        "${fieldItem.hint} *"
                    else
                        fieldItem.hint

                    val options = listOf("Option 1", "Option 2", "Option 3")
                    val adapter = ArrayAdapter(
                        root.context,
                        R.layout.simple_dropdown_item_1line,
                        options
                    )
                    dropdownField.setAdapter(adapter)
                }
            }
        }
    }


    companion object{
        val diffUtil = object : DiffUtil.ItemCallback<FieldItems>(){
            override fun areItemsTheSame(
                oldItem: FieldItems,
                newItem: FieldItems
            ): Boolean {
                return oldItem.fieldId == newItem.fieldId
            }

            override fun areContentsTheSame(
                oldItem: FieldItems,
                newItem: FieldItems
            ): Boolean {
                return oldItem == newItem
            }
        }
    }
}