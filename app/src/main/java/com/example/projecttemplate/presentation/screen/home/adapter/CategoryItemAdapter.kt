package com.example.projecttemplate.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.LayoutCategoryItemBinding
import com.example.projecttemplate.presentation.screen.home.model.CategoryModel
import com.example.projecttemplate.presentation.screen.util.GenericDiffUtil

class CategoryItemAdapter : ListAdapter<CategoryModel, CategoryItemAdapter.CategoryViewHolder>(
    GenericDiffUtil<CategoryModel>{it.id}
) {
    var onClick : ((CategoryModel) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        return CategoryViewHolder(
            binding = LayoutCategoryItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind()
    }

    inner class CategoryViewHolder(private val binding: LayoutCategoryItemBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind() = with(binding){
            val categoryItem = currentList[absoluteAdapterPosition]
            tvCategoryTitle.text = categoryItem.name
            tvCategoryTitle.setOnClickListener {
                onClick?.invoke(categoryItem)
            }

            val depth = categoryItem.depth.coerceAtMost(4)
            if (depth == 0) return
            dots.removeAllViews()

            repeat(depth) {
                val dot = View(root.context).apply {
                    background = ContextCompat.getDrawable(
                        context,
                        R.drawable.shape_circle
                    )

                    layoutParams = LinearLayout.LayoutParams(
                        dpToPx(10),
                        dpToPx(10)
                    ).apply {
                        rightMargin = dpToPx(4)
                    }
                }
                dots.addView(dot)
            }
        }

        private fun dpToPx(dp: Int): Int {
            return (dp * itemView.resources.displayMetrics.density).toInt()
        }
    }
}