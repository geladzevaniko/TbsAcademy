package com.example.homework14.screen.details

import android.icu.text.SimpleDateFormat
import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework14.OrderStatus
import com.example.homework14.R
import com.example.homework14.databinding.FragmentDetailsBinding
import com.example.homework14.screen.my_orders.adapters.TabsAdapter
import com.example.homework14.screen.base_fragment.BaseFragment
import com.example.homework14.view_model.SharedViewModel
import java.sql.Date
import java.util.Locale


class DetailsFragment : BaseFragment<FragmentDetailsBinding>(
    bindingInflater = FragmentDetailsBinding::inflate) {

    private lateinit var adapter : TabsAdapter
    private val viewModel : SharedViewModel by activityViewModels()
    private val args : DetailsFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        fillWithOrderDetails()
        drawStatusButtons()
        listeners()
    }

    override fun listeners() {
        updateStatus()
    }

    private fun fillWithOrderDetails() = with(binding){
        val orderItem = args.orderDetails
        val formattedDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            .format(Date(orderItem.data))
        tvOrderNumber.text = orderItem.id.toString()
        tvOrderDate.text = formattedDate
        tvTrackingNumber.text = root.context.getString(R.string.ik).plus(orderItem.trackingNumber)
        tvQuantityNumber.text = orderItem.quantity.toString()
        tvSubtotalNumber.text = root.context.getString(R.string.price).plus(orderItem.subTotal)

        if (args.orderDetails.status != OrderStatus.PENDING){
            btnStatusRecycler.visibility = View.GONE
        }
    }

    private fun drawStatusButtons() = with(binding){
        btnStatusRecycler.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        adapter = TabsAdapter(viewModel.statusButtons)
        btnStatusRecycler.adapter = adapter
    }

    private fun updateStatus(){
        adapter.statusOnClickListener = {selectedStatus ->
            binding.btnSave.setOnClickListener {
                viewModel.updateOrderStatus(args.orderDetails.id, selectedStatus)
                findNavController().popBackStack()
            }
        }
    }
}