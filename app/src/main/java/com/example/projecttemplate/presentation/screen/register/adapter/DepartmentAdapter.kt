package com.example.projecttemplate.presentation.screen.register.adapter

import android.content.Context
import android.widget.ArrayAdapter
import android.widget.Filter
import com.example.projecttemplate.R

class DepartmentAdapter(
    context: Context,
    private val departments: Array<String>
) : ArrayAdapter<String>(context, R.layout.item_dropdown, departments) {

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val results = FilterResults()
                results.values = departments
                results.count = departments.size
                return results
            }

            override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                notifyDataSetChanged()
            }
        }
    }
}