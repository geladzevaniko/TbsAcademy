package com.example.projecttemplate.presentation.screen.bottom_sheet


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import coil.load
import com.example.projecttemplate.databinding.FragmentBottomSheetBinding
import com.example.projecttemplate.presentation.screen.map.MapFragment.Companion.PLACE
import com.example.projecttemplate.presentation.screen.map.model.PlaceModel

import com.google.android.material.bottomsheet.BottomSheetDialogFragment


@Suppress("DEPRECATION")
class BottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentBottomSheetBinding? = null
    private val binding get() = _binding!!
    private lateinit var place: PlaceModel


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    private fun bind(){
        setUpBottomSheet()
    }

    private fun setUpBottomSheet() = with(binding){
        place = requireArguments().getParcelable(PLACE) ?: error("")
        tvTitle.text = place.title
        tvDescription.text = place.description
        imagePlace.load(place.imageUrl)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
