package com.example.homework14.screen.my_orders

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework14.R
import com.example.homework14.databinding.FragmentMyOrdersBinding
import com.example.homework14.screen.details.DetailsFragmentDirections
import com.example.homework14.screen.my_orders.adapters.OrderItemsAdapter
import com.example.homework14.screen.my_orders.adapters.TabsAdapter
import com.example.homework14.screen.base_fragment.BaseFragment
import com.example.homework14.view_model.SharedViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch


class MyOrdersFragment : BaseFragment<FragmentMyOrdersBinding>(
    bindingInflater = FragmentMyOrdersBinding::inflate) {

    private val viewModel : SharedViewModel by activityViewModels()
    private lateinit var adapter: TabsAdapter
    private val orderAdapter : OrderItemsAdapter by lazy { OrderItemsAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        drawStatusButtons()
        drawOrderItems()
        listeners()
    }

    override fun listeners() {
        openDetailsPage()
    }

    private fun drawStatusButtons() = with(binding){
        btnStatusRecycler.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        adapter = TabsAdapter(viewModel.statusButtons)
        btnStatusRecycler.adapter = adapter
    }

    private fun drawOrderItems() = with(binding){
        ordersRecycler.layoutManager = LinearLayoutManager(requireContext())
        ordersRecycler.adapter = orderAdapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.ordersList.
            combine(viewModel.selectedStatus) {orders, filterStatus ->
                orders.filter { it.status == filterStatus }
            }
            .collectLatest { filteredList ->
                orderAdapter.submitList(filteredList)
            }
        }
        adapter.statusOnClickListener = { status ->
            viewModel.statusFilter(status)
        }
    }

    private fun openDetailsPage(){
        orderAdapter.detailsOnClickListener = { orderDetails ->
            val action = MyOrdersFragmentDirections.actionMyOrdersFragmentToDetailsFragment(orderDetails)
            findNavController().navigate(action)
        }
    }
}