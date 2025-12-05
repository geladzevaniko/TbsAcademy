package com.example.projecttemplate.presentation.screen

import androidx.fragment.app.viewModels
import androidx.viewpager2.widget.ViewPager2
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.screen.adapter.LocationItemAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(bindingInflater = FragmentHomeBinding::inflate) {

    private val adapter by lazy { LocationItemAdapter() }

    private val viewModel: HomeViewModel by viewModels()
    override fun bind() {
        viewModel.onEvent(HomeEvent.LoadLocations)
        setUpViewPager()
        observe()
    }


    private fun setUpViewPager() = with(binding){
        binding.viewPager.adapter = adapter
        viewPager.orientation = ViewPager2.ORIENTATION_HORIZONTAL
    }

    override fun observe() {
        collectFlow(viewModel.locations){locations ->
            adapter.submitList(locations)
        }
    }

}