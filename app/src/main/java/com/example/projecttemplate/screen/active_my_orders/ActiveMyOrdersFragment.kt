package com.example.projecttemplate.screen.active_my_orders

import android.os.Bundle
import android.view.View
import com.example.projecttemplate.databinding.FragmentActiveMyOrdersBinding
import com.example.projecttemplate.models.OrderStatus
import com.example.projecttemplate.screen.active_my_orders.adapter.OrdersPageAdapter
import com.example.projecttemplate.screen.base.BaseFragment
import com.google.android.material.tabs.TabLayoutMediator



@Suppress("DEPRECATION")
class ActiveMyOrdersFragment : BaseFragment<FragmentActiveMyOrdersBinding>(
    bindingInflater = FragmentActiveMyOrdersBinding::inflate) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        drawOrderItems()
    }

    private fun drawOrderItems() = with(binding){
        val pageAdapter = OrdersPageAdapter(this@ActiveMyOrdersFragment)
        viewPager.adapter = pageAdapter

        TabLayoutMediator(tabLayout, viewPager){ tab, position ->
            tab.text = when(position){
                0 -> OrderStatus.ACTIVE.name.lowercase().replaceFirstChar { it.uppercase() }
                else -> OrderStatus.COMPLETED.name.lowercase().replaceFirstChar { it.uppercase() }
            }
        }.attach()
    }
}
