package com.example.projecttemplate.screen.active_my_orders.adapter

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.projecttemplate.screen.active_my_orders.tabs.ActiveOrdersFragment
import com.example.projecttemplate.screen.active_my_orders.tabs.CompletedOrdersFragment


class OrdersPageAdapter(fragment: Fragment) : FragmentStateAdapter(fragment){
    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        return when(position){
            ACTIVE -> ActiveOrdersFragment()
            else -> CompletedOrdersFragment()
        }
    }

    companion object{
        private const val ACTIVE = 0
    }
}
