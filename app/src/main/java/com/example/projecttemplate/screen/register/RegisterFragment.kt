package com.example.projecttemplate.screen.register

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.databinding.FragmentRegisterBinding
import com.example.projecttemplate.screen.base.BaseFragment
import com.example.projecttemplate.screen.register.adapters.FieldGroupsAdapter
import com.example.projecttemplate.view_model.FieldsViewModel
import kotlinx.coroutines.launch
import kotlin.getValue

class RegisterFragment : BaseFragment<FragmentRegisterBinding>(
    bindingInflater = FragmentRegisterBinding::inflate) {


    private val viewModel: FieldsViewModel by viewModels {
        ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)
    }
    private val adapter: FieldGroupsAdapter by lazy { FieldGroupsAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.loadFields()
        bind()
    }

    override fun bind() {
        drawFieldGroups()
    }

    private fun drawFieldGroups() = with(binding){
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.fieldList.collect { groups ->
                groupRecycler.layoutManager = LinearLayoutManager(requireContext())
                groupRecycler.adapter = adapter
                adapter.submitList(groups)
            }
        }

    }
}