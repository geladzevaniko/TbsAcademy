package com.example.homework13.screen.select_address

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework13.R
import com.example.homework13.databinding.FragmentSelectAddressBinding
import com.example.homework13.screen.base.BaseFragment
import com.example.homework13.view_model.SharedViewModel
import kotlin.getValue


class SelectAddressFragment : BaseFragment<FragmentSelectAddressBinding>(
    bindingInflater = FragmentSelectAddressBinding::inflate) {

    private val viewModel : SharedViewModel by activityViewModels()

    private val adapter : AddressAdapter by lazy { AddressAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
        drawAddressItems()
    }

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        openAddAddress()
        selectAddress()
        deleteAddress()
        editAddress()
    }

    private fun openAddAddress(){
        binding.btnAddAddress.setOnClickListener {
            findNavController().navigate(R.id.action_selectAddressFragment_to_addAddressFragment)
        }
    }

    private fun drawAddressItems() = with(binding){
        addressRecycler.layoutManager = LinearLayoutManager(context)
        addressRecycler.adapter = adapter
        adapter.submitList(viewModel.addressList)
    }

    private fun selectAddress()= with(viewModel){
        adapter.radioSetOnClickListener = {address ->
            addressList = addressList.map {
                it.copy(isSelected = it.id == address.id)
            }.toMutableList()

            adapter.submitList(addressList.toList())
        }
    }

    private fun editAddress(){
        adapter.editSetOnClickListener = { address ->
            val action = SelectAddressFragmentDirections.
            actionSelectAddressFragmentToAddAddressFragment(address)
            findNavController().navigate(action)
        }
    }

    private fun deleteAddress() = with(viewModel){
        adapter.itemSetOnLongClickListener = {address ->
            addressList = addressList.filter { it.id != address.id }.toMutableList()
            adapter.submitList(addressList)
        }
    }
}