package com.example.homework12.ui.items_catalog

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework12.databinding.FragmentItemsCatalogBinding
import com.example.homework12.ui.base.BaseFragment
import com.example.homework12.view_model.SharedViewModel
import com.google.android.material.snackbar.Snackbar
import kotlin.getValue

class ItemsCatalogFragment : BaseFragment<FragmentItemsCatalogBinding>(
    bindingInflater = FragmentItemsCatalogBinding::inflate) {

    private val viewModel : SharedViewModel by activityViewModels()
    private lateinit var adapter: CategoryAdapter
    private lateinit var productAdapter : ProductItemsAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind(){
        drawCategory()
        drawProductItems()
    }

    override fun listeners(){
        productFilter()
    }

    private fun drawCategory(){
        adapter = CategoryAdapter(viewModel.itemsCategory)
        binding.categoryRecycler.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.categoryRecycler.adapter = adapter
    }

    private fun drawProductItems(){
        productAdapter = ProductItemsAdapter(viewModel.productItemsList)
        binding.itemsRecycler.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.itemsRecycler.adapter = productAdapter
    }

    private fun productFilter(){
        adapter.onClick = { selectedCategory ->
            Snackbar.make(binding.root, "Clicked: ${selectedCategory.btnTag}", Snackbar.LENGTH_SHORT).show()

            val filteredList = viewModel.productItemsList.filter {
                it.category == selectedCategory.btnTag
            }
            println(filteredList)
        }
    }
}