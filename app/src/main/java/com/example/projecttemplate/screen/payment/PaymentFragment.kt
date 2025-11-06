package com.example.projecttemplate.screen.payment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.setFragmentResultListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentPaymentBinding
import com.example.projecttemplate.models.CardItem
import com.example.projecttemplate.screen.base.BaseFragment
import com.example.projecttemplate.screen.delete_card.DeleteBottomSheetFragment
import com.example.projecttemplate.screen.payment.adapter.CardAdapter
import com.example.projecttemplate.utility.FragmentKeys.ADD_CARD_REQUEST
import com.example.projecttemplate.utility.FragmentKeys.CARD_DETAILS
import com.example.projecttemplate.utility.FragmentKeys.CARD_SELECTED
import com.example.projecttemplate.utility.FragmentKeys.DELETE_CARD_REQUEST
import com.example.projecttemplate.utility.FragmentKeys.SELECTED_CARD
import com.example.projecttemplate.view_model.CardViewModel
import kotlinx.coroutines.launch


@Suppress("DEPRECATION")
class PaymentFragment : BaseFragment<FragmentPaymentBinding>(
    bindingInflater = FragmentPaymentBinding::inflate) {

    private val viewModel: CardViewModel by  viewModels {
        ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)
    }
    private val adapter: CardAdapter by lazy { CardAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.loadCards()
        bind()
    }

    override fun bind() {
        deleteCard()
        drawCards()
        getNewCard()
        listeners()
    }

    override fun listeners() {
        openAddNewCardPage()
        askCardDelete()
    }

    private fun drawCards() = with(binding){
        cardsViewPager.adapter = adapter
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.cardList.collect { cardList ->
                adapter.submitList(cardList)
            }
        }
    }

    private fun getNewCard(){
        setFragmentResultListener(ADD_CARD_REQUEST){_, bundle ->
            val newCard = bundle.getParcelable<CardItem>(CARD_DETAILS)
            newCard?.let{
                viewModel.addNewCard(it)
            }
        }
    }

    private fun deleteCard(){
        setFragmentResultListener(DELETE_CARD_REQUEST){_, bundle ->
            val selectedCard = bundle.getParcelable<CardItem>(CARD_SELECTED)
            selectedCard?.let {
                viewModel.deleteCard(selectedCard)
            }
        }
    }

    private fun askCardDelete(){
        adapter.cardLongPressListener = {selectedCard ->
            val bundle = Bundle().apply {
                putParcelable(SELECTED_CARD, selectedCard)
            }
            val deleteBottomSheet = DeleteBottomSheetFragment().apply {
                arguments = bundle
            }
            deleteBottomSheet.show(parentFragmentManager, "DeleteBottomSheet")
        }
    }

    private fun openAddNewCardPage(){
        binding.btnAddNew.setOnClickListener {
            findNavController().navigate(R.id.action_paymentFragment_to_addNewCardFragment)
        }
    }
}