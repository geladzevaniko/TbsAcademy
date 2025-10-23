package com.example.homework12.ui.items_catalog

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework12.databinding.FragmentItemsCatalogBinding
import com.example.homework12.ui.base.BaseFragment
import com.example.homework12.view_model.SharedViewModel
import kotlin.getValue

class ItemsCatalogFragment : BaseFragment<FragmentItemsCatalogBinding>(
    bindingInflater = FragmentItemsCatalogBinding::inflate) {

    private val viewModel : SharedViewModel by activityViewModels()
    private lateinit var adapter: CategoryAdapter
    val productAdapter : ProductItemsAdapter by lazy { ProductItemsAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind(){
        drawCategory()
        drawProductItems()
        listeners()
    }

    override fun listeners(){
        productFilter()
    }

    private fun drawCategory() = with(binding){
        adapter = CategoryAdapter(viewModel.itemsCategory)
        categoryRecycler.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        categoryRecycler.adapter = adapter
    }

    private fun drawProductItems() = with(binding){
        itemsRecycler.layoutManager = GridLayoutManager(requireContext(), 2)
        itemsRecycler.adapter = productAdapter
        productAdapter.submitList(viewModel.productItemsList)
    }

    private fun productFilter(){
        adapter.onClick = { selectedCategory ->
            if(selectedCategory.btnTag == "all"){
                productAdapter.submitList(viewModel.productItemsList)
            }else{
                val filteredList = viewModel.productItemsList.filter {
                    it.category == selectedCategory.btnTag
                }
                productAdapter.submitList(filteredList)
            }

            viewModel.selectedBtn = selectedCategory.btnTag
        }
    }
}