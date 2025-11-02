package com.example.projecttemplate.screen.active_my_orders

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.databinding.FragmentActiveMyOrdersBinding
import com.example.projecttemplate.screen.active_my_orders.adapter.OrderItemsAdapter
import com.example.projecttemplate.screen.base.BaseFragment
import com.example.projecttemplate.view_model.OrdersViewModel
import kotlinx.coroutines.launch



class ActiveMyOrdersFragment : BaseFragment<FragmentActiveMyOrdersBinding>(
    bindingInflater = FragmentActiveMyOrdersBinding::inflate) {

    private val viewModel: OrdersViewModel by activityViewModels()
    private val orderAdapter: OrderItemsAdapter by lazy { OrderItemsAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        drawOrderItems()
    }

    private fun drawOrderItems() = with(binding){
        ordersRecycler.layoutManager = LinearLayoutManager(requireContext())
        ordersRecycler.adapter = orderAdapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.ordersList.collect {
                orderAdapter.submitList(viewModel.ordersList.value)
            }
        }
    }
}
