package com.example.projecttemplate.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.projecttemplate.domain.usecase.GetCategoryUseCase
import com.example.projecttemplate.presentation.common.BaseViewModel
import com.example.projecttemplate.presentation.screen.home.mapper.toPresentation
import com.example.projecttemplate.presentation.screen.home.model.CategoryModel
import com.example.projecttemplate.presentation.screen.home.util.flattenList
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getCategoryUseCase: GetCategoryUseCase
) : BaseViewModel<HomeState, HomeEvent, Unit>(HomeState()) {

    private val searchQuery = MutableStateFlow("")

    init {
        observeSearch()
    }

    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnSearchChange -> searchQuery.value = event.query
            is HomeEvent.OnCategoryClick -> onCategoryClick(event.category)
        }
    }

    @OptIn(FlowPreview::class)
    private fun observeSearch() {
        viewModelScope.launch {
            searchQuery
                .debounce(SEARCH_WAIT_TIME)
                .distinctUntilChanged()
                .filter { it.isNotBlank() }
                .collect { query ->
                    loadCategory(query)
                }
        }
    }

    private fun loadCategory(query: String) {
        handleResponse(
            apiCall = { getCategoryUseCase.invoke(query) },
            onSuccess = {
                updateState {
                    copy(
                        categoryList = flattenList(it.map { it.toPresentation() }),
                        parentCategory = it.map { it.toPresentation() },
                    )
                }
            },
            onError = { updateState { copy(error = it) } },
            onLoading = { updateState { copy(loader = it.isLoading) } }
        )
    }

    private fun onCategoryClick(clickedCategory: CategoryModel) {
//        clickedCategory.isExpanded = !clickedCategory.isExpanded
//        val updatedFlattenedList = flattenList(state.value.parentCategory)
//        updateState { copy(categoryList = updatedFlattenedList) }
    }

    companion object {
        const val SEARCH_WAIT_TIME = 500L
    }
}