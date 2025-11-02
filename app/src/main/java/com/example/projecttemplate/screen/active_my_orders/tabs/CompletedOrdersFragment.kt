package com.example.projecttemplate.screen.active_my_orders.tabs

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.databinding.LayoutFragmentOrdersBinding
import com.example.projecttemplate.models.OrderStatus
import com.example.projecttemplate.screen.active_my_orders.adapter.OrderItemsAdapter
import com.example.projecttemplate.screen.base.BaseFragment
import com.example.projecttemplate.screen.review.ReviewBottomSheetFragment
import com.example.projecttemplate.view_model.OrdersViewModel
import kotlinx.coroutines.launch


class CompletedOrdersFragment : BaseFragment<LayoutFragmentOrdersBinding>(
    bindingInflater = LayoutFragmentOrdersBinding::inflate) {

    private val viewModel: OrdersViewModel by activityViewModels()
    private val adapter: OrderItemsAdapter by lazy { OrderItemsAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        drawRecycler()
        listeners()
    }

    override fun listeners() {
        openReview()
    }

    private fun drawRecycler(){
        binding.ordersRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.ordersRecycler.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.ordersList.collect { list ->
                adapter.submitList(list.filter { it.status == OrderStatus.COMPLETED })
            }
        }
    }

    private fun openReview(){
        adapter.reviewClickListener = { orderDetails ->
            val bundle = Bundle().apply {
                putParcelable("ORDER_DETAILS", orderDetails)
            }
            val reviewFragment = ReviewBottomSheetFragment().apply {
                arguments = bundle
            }
            reviewFragment.show(childFragmentManager, "ReviewBottomSheet")
        }
    }
}