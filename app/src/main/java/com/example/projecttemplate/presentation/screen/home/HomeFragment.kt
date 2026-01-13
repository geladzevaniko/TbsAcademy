package com.example.projecttemplate.presentation.screen.home

import android.net.Uri
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.screen.choose_bottomsheet.ChooseBottomSheetFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
@Suppress("DEPRECATION")
class HomeFragment : BaseFragment<FragmentHomeBinding>(
    bindingInflater = FragmentHomeBinding::inflate) {

    private val viewModel: HomeViewModel by viewModels()

    override fun bind() {
        listeners()
        observes()
    }

    override fun listeners() {
        chooseImg()
    }

    override fun observes() {
        collectFlow(viewModel.state){state ->
            handleState(state)
        }
    }

    private fun chooseImg(){
        binding.btnChooseImg.setOnClickListener {
            val bottomSheet = ChooseBottomSheetFragment()
            bottomSheet.show(parentFragmentManager, IMAGE_BOTTOM_SHEET)
        }

        parentFragmentManager.setFragmentResultListener(
            REQUEST_KEY, viewLifecycleOwner
        ){_, bundle ->
            val uri: Uri? = bundle.getParcelable(ITEM_KEY)
            uri?.let {
                binding.image.setImageURI(it)
                uploadImage(it.toString())
            }
        }
    }

    private fun uploadImage(imageUri: String){
        binding.btnUpload.setOnClickListener {
            viewModel.onEvent(HomeEvent.UploadImg(imageUri))
        }
    }

    private fun handleState(state: HomeState) = with(binding){
        loader.isVisible = state.loader
        state.error?.let {
            root.snackBar(it)
        }
    }

    companion object {
        const val IMAGE_BOTTOM_SHEET = "ImageBottomSheet"
        const val REQUEST_KEY = "photo_request"
        const val ITEM_KEY = "uri"
    }
}