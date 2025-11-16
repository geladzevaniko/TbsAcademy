package com.example.projecttemplate.presentation.screen.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.screen.base_fragment.BaseFragment

class HomeFragment : BaseFragment<FragmentHomeBinding>(
    bindingInflater = FragmentHomeBinding::inflate) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        openProfilePage()
    }

    private fun openProfilePage(){
        binding.imgBtnProfile.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_loggedUserFragment)
        }
    }

}