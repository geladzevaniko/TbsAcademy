package com.example.projecttemplate.screen.delete_card

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.fragment.app.setFragmentResult
import com.example.projecttemplate.databinding.FragmentDeleteBottomSheetBinding
import com.example.projecttemplate.models.CardItem
import com.example.projecttemplate.utility.FragmentKeys.CARD_SELECTED
import com.example.projecttemplate.utility.FragmentKeys.DELETE_CARD_REQUEST
import com.example.projecttemplate.utility.FragmentKeys.SELECTED_CARD
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment


@Suppress("DEPRECATION")
class DeleteBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentDeleteBottomSheetBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentDeleteBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        returnResponse()
    }

    private fun returnResponse() = with(binding){
        val selectedCard = arguments?.getParcelable<CardItem>(SELECTED_CARD)
        btnYes.setOnClickListener {
            val result = Bundle().apply {
                putParcelable(CARD_SELECTED, selectedCard)
            }
            setFragmentResult(DELETE_CARD_REQUEST, result)
            dismiss()
            println(result)
        }

        btnNo.setOnClickListener {
            dismiss()
        }
    }

    override fun onStart() {
        super.onStart()

        val dialog = dialog as BottomSheetDialog
        val bottomSheet = dialog.findViewById<View>(com.google.android.material.R.id.design_bottom_sheet) as FrameLayout?

        if (bottomSheet != null) {
            val behavior = BottomSheetBehavior.from(bottomSheet)

            val displayMetrics = resources.displayMetrics
            val screenHeight = displayMetrics.heightPixels

            val desiredHeight = (screenHeight * 0.20).toInt()

            val layoutParams = bottomSheet.layoutParams
            layoutParams.height = desiredHeight
            bottomSheet.layoutParams = layoutParams

            behavior.state = BottomSheetBehavior.STATE_EXPANDED
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}