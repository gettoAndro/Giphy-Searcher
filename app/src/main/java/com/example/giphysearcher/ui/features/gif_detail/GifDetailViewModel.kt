package com.example.giphysearcher.ui.features.gif_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.giphysearcher.domain.usecase.GetGifByIdUseCase
import com.example.giphysearcher.ui.common.ViewModelWithStateAndEvents
import com.example.giphysearcher.ui.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GifDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getGifByIdUseCase: GetGifByIdUseCase
) :
    ViewModelWithStateAndEvents<GifDetailState, GifDetailEvent>(
        savedStateHandle = savedStateHandle,
        stateOnInit = GifDetailState()
    ) {

    init {
        val id = savedStateHandle.toRoute<Screen.GifDetailScreen>().id
        getGif(id)
    }

    private fun getGif(id: String) {
        viewModelScope.launch {
            setState { copy(isLoading = true) }
            getGifByIdUseCase(id)
                .onSuccess {
                    setState { copy(item = it) }
                }
                .onFailure {
                    setState { copy(isError = true) }
                }
            setState { copy(isLoading = false) }
        }
    }
}