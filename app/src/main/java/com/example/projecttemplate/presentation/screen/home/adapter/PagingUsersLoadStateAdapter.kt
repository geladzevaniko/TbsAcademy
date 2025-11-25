package com.example.projecttemplate.presentation.screen.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.LoadState
import androidx.paging.LoadStateAdapter
import androidx.recyclerview.widget.RecyclerView

import com.example.projecttemplate.databinding.LayoutPagingFooterBinding
import com.example.projecttemplate.presentation.extensions.hide
import com.example.projecttemplate.presentation.extensions.show

class PagingUsersLoadStateAdapter(private val retry: () -> Unit)
    : LoadStateAdapter<PagingUsersLoadStateAdapter.LoadStateViewHolder>(){


    override fun onCreateViewHolder(parent: ViewGroup, loadState: LoadState): LoadStateViewHolder {
        return LoadStateViewHolder(
            binding = LayoutPagingFooterBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: LoadStateViewHolder, loadState: LoadState) {
        holder.bind(loadState)
    }

    inner class LoadStateViewHolder(private val binding: LayoutPagingFooterBinding)
        : RecyclerView.ViewHolder(binding.root){

        fun bind(loadState: LoadState) = with(binding){
            when(loadState){
                is LoadState.Loading -> {
                    progressBar.show()
                    btnRetry.hide()
                }
                is LoadState.Error -> {
                    progressBar.hide()
                    btnRetry.show()
                    btnRetry.setOnClickListener { retry() }
                }
                else -> {
                    progressBar.hide()
                    btnRetry.hide()
                }
            }
        }
    }
}