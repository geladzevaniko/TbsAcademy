package com.example.homework13.screen.add_address

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.homework13.R
import com.example.homework13.databinding.FragmentAddAddressBinding
import com.example.homework13.extensions.hide
import com.example.homework13.extensions.show
import com.example.homework13.extensions.snackBar
import com.example.homework13.models.AddressItem
import com.example.homework13.screen.base.BaseFragment
import com.example.homework13.view_model.SharedViewModel


class AddAddressFragment : BaseFragment<FragmentAddAddressBinding>(
    bindingInflater = FragmentAddAddressBinding::inflate) {

    private val viewModel : SharedViewModel by activityViewModels()

    private val args: AddAddressFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind(){
        listeners()
        changeForEdit()
    }

    override fun listeners() {
        addAddress()
        editAddress()
    }

    private fun addAddress() = with(binding){
        btnAddAddress.setOnClickListener {
            val addressDetails = getAddress()
            if (validation() && locationExists()){
                viewModel.addressList.add(0, addressDetails)
                root.snackBar(getString(R.string.success_address_added))
                findNavController().navigate(R.id.action_addAddressFragment_to_selectAddressFragment)
            }
        }
    }

    private fun editAddress() = with(viewModel){
        binding.btnEditAddress.setOnClickListener {
            val updatedAddress = getAddress()
            if (validation() && locationExists()){
                for(i in 0 until  addressList.size){
                    if(addressList[i].id == args.addressItem?.id){
                        addressList[i] = updatedAddress
                        addressList[i].isSelected = true
                        findNavController().popBackStack()
                    }
                }
            }
        }
    }

    private fun locationExists() : Boolean = with(viewModel){
        var result = true
        if (addressList.isNotEmpty()){
            val newAddress = getAddress()
            for(oldAddress in addressList){
                if (oldAddress.title == newAddress.title && oldAddress.address == newAddress.address){
                    binding.root.snackBar(getString(R.string.error_location_exists))
                    result = false
                }
            }
        }
        return result
    }

    private fun validation() : Boolean = with(binding) {
        val addressDetails = getAddress()
        return if (addressDetails.title.isEmpty() || addressDetails.address.isEmpty()){
            root.snackBar(getString(R.string.error_field_empty))
            false
        }else{
            true
        }
    }

    private fun changeForEdit() =with(binding){
        val addressObjet = args.addressItem
        addressObjet?.let {
            etLocationName.setText(addressObjet.title)
            etAddress.setText(addressObjet.address)
            btnEditAddress.show()
            btnAddAddress.hide()
            tvDescription.text = getString(R.string.change_address_here)
        }
    }

    private fun getAddress() : AddressItem = with(binding){
        AddressItem(
            id = System.currentTimeMillis(),
            title = etLocationName.text.toString(),
            address = etAddress.text.toString()
        )
    }

}