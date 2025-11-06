package com.example.projecttemplate.screen.add_new_card

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.RadioButton
import androidx.fragment.app.setFragmentResult
import androidx.navigation.fragment.findNavController
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentAddNewCardBinding
import com.example.projecttemplate.extensions.snackBar
import com.example.projecttemplate.models.CardItem
import com.example.projecttemplate.screen.base.BaseFragment
import com.example.projecttemplate.utility.FragmentKeys.ADD_CARD_REQUEST
import com.example.projecttemplate.utility.FragmentKeys.CARD_DETAILS


class AddNewCardFragment : BaseFragment<FragmentAddNewCardBinding>(
    bindingInflater = FragmentAddNewCardBinding::inflate) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        addNewCar()
        expiresFormatter()
    }

    private fun addNewCar() = with(binding){
        binding.btnAddCard.setOnClickListener {
            val cardDetails = getInputInfo()
            if (validation(cardDetails)){
                val result = Bundle().apply {
                    putParcelable(CARD_DETAILS, cardDetails)
                }
                setFragmentResult(ADD_CARD_REQUEST, result)
                findNavController().popBackStack()
            }
        }
    }

    private fun validation(cardDetails: CardItem) : Boolean = with(binding){
        val nameRegex =  Regex("^[A-Z][a-z]+\\s[A-Z][a-z]+$")
        var result = true

        with(cardDetails){
            if (
                holderName.isEmpty() ||
                cardNumber.isEmpty() ||
                expiry.isEmpty() ||
                cvv.isEmpty()
            ){
                result = false
                root.snackBar(getString(R.string.error_empty_field))
            }else if(!nameRegex.matches(holderName)){
                result = false
                root.snackBar(getString(R.string.error_invalid_name_format))
            } else if (cardNumber.length != 16){
                result = false
                root.snackBar(getString(R.string.error_invalid_card_number))
            }else if (expiry.length != 5){
                result = false
                root.snackBar(getString(R.string.error_invalid_expiry))
            }else if(cvv.length != 3){
                result = false
                root.snackBar(getString(R.string.error_invalid_cvv))
            }
            return result
        }
    }

    private fun expiresFormatter() = with(binding){
        etExpires.addTextChangedListener(object : TextWatcher{
            private var isEditing = false

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                if(isEditing) return
                isEditing = true

                val digits = s.toString().replace("/", "")
                val formatted = when{
                    digits.length >= 2 -> digits.substring(0,2) + "/" + digits.substring(2)
                    else -> digits
                }

                etExpires.setText(formatted)
                binding.etExpires.setSelection(formatted.length)

                isEditing = false
            }
        })
    }

    private fun getInputInfo() : CardItem = with(binding){
        val selectedRadioId = radioGroupCard.checkedRadioButtonId
        val selectedRadioButton = radioGroupCard.findViewById<RadioButton>(selectedRadioId)
        val selectedType = selectedRadioButton.text.toString()

        CardItem(
            type = selectedType,
            holderName = etCardHolderName.text.toString().trim(),
            cardNumber = etCardNumber.text.toString(),
            expiry = etExpires.text.toString(),
            cvv = etCvv.text.toString(),
            image = when(selectedType.lowercase()){
                "mastercard" -> "android.resource://com.example.projecttemplate/mipmap/master_card"
                "visa" -> "android.resource://com.example.projecttemplate/mipmap/visa_card"
                else-> "android.resource://com.example.projecttemplate/mipmap/default_card"
            }
        )
    }
}
