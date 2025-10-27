package com.example.quiz3.screen.conifguration_page

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.quiz3.databinding.FragmentConfigurationBinding
import com.example.quiz3.extensions.snackBar
import com.example.quiz3.screen.base.BaseFragment
import com.example.quiz3.view_model.SharedViewModel
import kotlin.getValue
import com.example.quiz3.R


class ConfigurationFragment : BaseFragment<FragmentConfigurationBinding>(
    bindingInflater = FragmentConfigurationBinding::inflate) {


    private val viewModel : SharedViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        listeners()
    }

    override fun listeners() {
        startGame()
    }

    private fun startGame() = with(binding){
        btnStartGame.setOnClickListener {
            val btnQuantityX = etQuantityX.text.toString()
            if (validation()){
                viewModel.btnQualityX = btnQuantityX.toInt()
                findNavController().navigate(R.id.action_configurationFragment_to_startedGameFragment)
            }
        }
    }

    private fun validation() : Boolean = with(binding){
        val btnQuantityX = etQuantityX.text.toString()
        var result = true

        if (btnQuantityX.isEmpty()){
             root.snackBar(getString(R.string.error_fill_fields))
            result = false
        }

        if (btnQuantityX.toInt() < 3 || btnQuantityX.toInt() > 5) {
            root.snackBar(getString(R.string.error_number_range))
            return false
        }

        return result
    }
}