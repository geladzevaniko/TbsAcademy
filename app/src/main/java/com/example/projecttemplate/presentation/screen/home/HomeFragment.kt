package com.example.projecttemplate.presentation.screen.home

import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.databinding.FragmentHomeBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extensions.collectFlow
import com.example.projecttemplate.presentation.extensions.snackBar
import com.example.projecttemplate.presentation.screen.home.adapter.CategoryItemAdapter
import com.example.projecttemplate.presentation.screen.home.model.CategoryModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(
    bindingInflater = FragmentHomeBinding::inflate) {

    private val viewModel: HomeViewModel by viewModels()
    private val categoryAdapter: CategoryItemAdapter by lazy { CategoryItemAdapter() }

    override fun bind() {
        observes()
        listeners()
    }

    override fun listeners() {
        showSubCategory()
        loadCategory()
    }

    override fun observes() {
        collectFlow(viewModel.state){state ->
            setUpCategoryAdapter(state.categoryList)
            state.error?.let{
                binding.root.snackBar(state.error)
            }
        }
    }

    private fun loadCategory() {
        binding.etSearch.doOnTextChanged { text, _, _, _ ->
            val query = text?.toString().orEmpty()
            viewModel.onEvent(HomeEvent.OnSearchChange(query))
        }
    }

    private fun setUpCategoryAdapter(categoryList: List<CategoryModel>){
        binding.recyclerCategory.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = categoryAdapter
        }
        categoryAdapter.submitList(categoryList)
    }

    private fun showSubCategory(){
        categoryAdapter.onClick = { category ->
            viewModel.onEvent(HomeEvent.OnCategoryClick(category))
        }
    }
}