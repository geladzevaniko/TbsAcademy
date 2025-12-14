package com.example.projecttemplate.presentation.screen.home

import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.screen.map.MapFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(
    bindingInflater = FragmentHomeBinding::inflate
) {


    override fun bind() {
        setUpMap()
    }

    private fun setUpMap() = with(binding){
        if (childFragmentManager.findFragmentById(R.id.mapContainer) == null) {
            childFragmentManager.beginTransaction()
                .replace(R.id.mapContainer, MapFragment())
                .commit()
        }
    }

}