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
import com.example.projecttemplate.view_model.OrdersViewModel
import kotlinx.coroutines.launch


class ActiveOrdersFragment : BaseFragment<LayoutFragmentOrdersBinding>(
    bindingInflater = LayoutFragmentOrdersBinding::inflate) {

    private val viewModel: OrdersViewModel by activityViewModels()
    private val adapter: OrderItemsAdapter by lazy { OrderItemsAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        drawRecycler()
    }

    private fun drawRecycler(){
        binding.ordersRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.ordersRecycler.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.ordersList.collect { list ->
                adapter.submitList(list.filter { it.status == OrderStatus.ACTIVE })
            }
        }
    }
}