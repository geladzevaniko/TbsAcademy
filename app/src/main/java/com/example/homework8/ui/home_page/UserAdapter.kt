package com.example.homework8.ui.home_page

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.homework8.R
import com.example.homework8.model.User

class UserAdapter(private val context: Context, private val users: MutableList<User>)
    : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {
    var onUserLongPress: ((User) -> Unit)? = null
    class UserViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        val tvFirstName: TextView = itemView.findViewById(R.id.tvUserFirstName)
        val tvLastName: TextView = itemView.findViewById(R.id.tvUserLastName)
        val tvAge: TextView = itemView.findViewById(R.id.tvUserAge)
        val tvEmail: TextView = itemView.findViewById(R.id.tvUserEmail)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_layout, parent, false)
        return UserViewHolder(itemView)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val currentItem = users[position]
        holder.tvFirstName.text = currentItem.firstName
        holder.tvLastName.text = currentItem.lastName
        holder.tvAge.text = "${context.getString(R.string.age)} ${currentItem.age}"
        holder.tvEmail.text = currentItem.email

        holder.itemView.setOnLongClickListener {
            onUserLongPress?.invoke(currentItem)
            true
        }
    }

    override fun getItemCount(): Int = users.size
}
