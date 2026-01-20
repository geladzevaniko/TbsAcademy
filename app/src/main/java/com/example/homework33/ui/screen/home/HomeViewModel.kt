package com.example.homework33.ui.screen.home

import com.example.homework33.domain.usecase.category.FetchCategoryUseCase
import com.example.homework33.domain.usecase.product.FetchProductUseCase
import com.example.homework33.ui.screen.common.BaseViewModel
import com.example.homework33.ui.screen.home.mapper.category.toPresentation
import com.example.homework33.ui.screen.home.mapper.product.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val fetchProductUseCase: FetchProductUseCase,
    private val fetchCategoryUseCase: FetchCategoryUseCase
) : BaseViewModel<HomeState, HomeEvent, Unit>(HomeState()) {


    override fun onEvent(event: HomeEvent) {
        when(event){
            is HomeEvent.FetchProduct -> fetchProduct(event.category)
            HomeEvent.FetchCategory -> fetchCategory()
        }
    }

    private fun fetchProduct(category: String) {
        handleResponse(
            apiCall = { fetchProductUseCase(category) },
            onSuccess = { updateState { copy(productList = it.toPresentation()) } },
            onError = { updateState { copy(error = it) } },
            onLoading = { updateState { copy(loader = it.isLoading) } }
        )
    }

    private fun fetchCategory() {
        handleResponse(
            apiCall = { fetchCategoryUseCase() },
            onSuccess = { updateState { copy(categoryList = it.toPresentation()) } },
            onError = { updateState { copy(error = it) } },
            onLoading = { updateState { copy(loader = it.isLoading) } }
        )
    }
}