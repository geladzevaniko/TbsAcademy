package com.example.projecttemplate.screen.review

import android.content.res.ColorStateList
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.navigation.fragment.navArgs
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentReviewBottomSheetBinding
import com.example.projecttemplate.models.OrderItem
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment


@Suppress("DEPRECATION")
class ReviewBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentReviewBottomSheetBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentReviewBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        bind()
    }

    override fun onStart() {
        super.onStart()

        val dialog = dialog as BottomSheetDialog
        val bottomSheet = dialog.findViewById<View>(com.google.android.material.R.id.design_bottom_sheet) as FrameLayout?

        if (bottomSheet != null) {
            val behavior = BottomSheetBehavior.from(bottomSheet)

            val displayMetrics = resources.displayMetrics
            val screenHeight = displayMetrics.heightPixels

            val desiredHeight = (screenHeight * 0.70).toInt()

            val layoutParams = bottomSheet.layoutParams
            layoutParams.height = desiredHeight
            bottomSheet.layoutParams = layoutParams

            behavior.state = BottomSheetBehavior.STATE_EXPANDED
        }
    }

    private fun bind(){
        drawOrderItem()
    }

    private fun drawOrderItem() = with(binding){
        val orderDetails = arguments?.getParcelable<OrderItem>("ORDER_DETAILS")
        orderDetails?.let {
            imgProduct.setImageResource(orderDetails.image)
            tvTitle.text = orderDetails.title
            tvQtyNumber.text = orderDetails.quantity.toString()
            colorName.text = orderDetails.colorName
            val colorInt = ContextCompat.getColor(root.context, orderDetails.color)
            ViewCompat.setBackgroundTintList(colorCircle, ColorStateList.valueOf(colorInt))
            tvPrice.text = orderDetails.price.toString()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}