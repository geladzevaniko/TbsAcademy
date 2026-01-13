package com.example.projecttemplate.presentation.screen.choose_bottomsheet

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.os.bundleOf
import com.example.projecttemplate.databinding.FragmentChooseBottomSheetBinding
import com.example.projecttemplate.presentation.screen.home.HomeFragment.Companion.ITEM_KEY
import com.example.projecttemplate.presentation.screen.home.HomeFragment.Companion.REQUEST_KEY
import com.example.projecttemplate.presentation.screen.util.createCameraPictureUri
import com.google.android.material.bottomsheet.BottomSheetDialogFragment


class ChooseBottomSheetFragment : BottomSheetDialogFragment() {
    private var _binding: FragmentChooseBottomSheetBinding? = null
    private val binding get() = _binding!!
    private lateinit var cameraImageUri : Uri


    private val pickImageLuncher =
        registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            uri?.let {
                parentFragmentManager.setFragmentResult(
                    REQUEST_KEY,
                    bundleOf(ITEM_KEY to it)
                )
                dismiss()
            }
        }

    private val takePictureLauncher =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                parentFragmentManager.setFragmentResult(
                    REQUEST_KEY,
                    bundleOf(ITEM_KEY to cameraImageUri)
                )
                dismiss()
            }
        }


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentChooseBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    private fun bind() {
        listeners()
    }

    private fun listeners() {
        chooseImg()
        takePicture()
    }

    private fun chooseImg() {
        binding.btnChooseImg.setOnClickListener {
            pickImageLuncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        }
    }

    private fun takePicture(){
        binding.btnTakePicture.setOnClickListener {
            cameraImageUri = createCameraPictureUri(requireContext())
            takePictureLauncher.launch(cameraImageUri)
        }
    }
}