package com.example.composetemplate.ui.screen.home

import com.example.composetemplate.domain.usecase.post.FetchPostUserCase
import com.example.composetemplate.domain.usecase.story.FetchStoryUseCase
import com.example.composetemplate.ui.common.BaseViewModel
import com.example.composetemplate.ui.screen.home.mapper.post.toPresentation
import com.example.composetemplate.ui.screen.home.mapper.story.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val fetchStoryUseCase: FetchStoryUseCase,
    private val fetchPostUserCase: FetchPostUserCase
): BaseViewModel<HomeState, Unit, HomeSideEffect>(HomeState()){

    init {
        fetchStory()
        fetchPost()
    }

    private fun fetchStory(){
        handleResponse(
            apiCall = { fetchStoryUseCase() },
            onSuccess = { updateState { copy(storyList = it.toPresentation()) } },
            onError = { emitSideEffect(HomeSideEffect.ShowSnackBar(it)) },
            onLoading = { updateState { copy(isLoading = it.isLoading) } }
        )
    }

    private fun fetchPost(){
        handleResponse(
            apiCall = { fetchPostUserCase() },
            onSuccess = { updateState { copy(postList = it.toPresentation()) } },
            onError = { emitSideEffect(HomeSideEffect.ShowSnackBar(it))},
            onLoading = { updateState { copy(isLoading = it.isLoading) } }
        )
    }
}