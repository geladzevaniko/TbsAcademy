package com.example.projecttemplate.screen.add_new_card

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentAddNewCardBinding
import com.example.projecttemplate.screen.base.BaseFragment


class AddNewCardFragment : BaseFragment<FragmentAddNewCardBinding>(
    bindingInflater = FragmentAddNewCardBinding::inflate) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {

    }

    override fun listeners() {

    }
}