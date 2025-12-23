package com.example.projecttemplate.presentation.screen.my_events

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentEventDetailBinding
import com.example.projecttemplate.presentation.common.BaseFragment


class MyEventsFragment : BaseFragment<FragmentEventDetailBinding>(
    bindingInflater = FragmentEventDetailBinding::inflate) {

    override fun bind() {
        listeners()
    }
}