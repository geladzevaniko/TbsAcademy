package com.example.projecttemplate.screen.payment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentPaymentBinding
import com.example.projecttemplate.screen.base.BaseFragment


class PaymentFragment : BaseFragment<FragmentPaymentBinding>(
    bindingInflater = FragmentPaymentBinding::inflate) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        binding.btnAddNew.setOnClickListener {
            findNavController().navigate(R.id.action_paymentFragment_to_addNewCardFragment)
        }
    }

    override fun listeners() {

    }
}