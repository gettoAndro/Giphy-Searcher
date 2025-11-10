package com.example.giphysearcher.ui.features.searcher

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.giphysearcher.domain.usecase.SearchGifsUseCase
import com.example.giphysearcher.ui.common.ViewModelWithStateAndEvents
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GifSearcherViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val searchGifsUseCase: SearchGifsUseCase
) :
    ViewModelWithStateAndEvents<GifSearcherState, GifSearcherEvent>(
        savedStateHandle = savedStateHandle,
        stateOnInit = GifSearcherState()
    ) {

        companion object {
            private const val PAGE_SIZE = 25
        }

    private var searchJob: Job? = null

    fun onAction(action: GifSearcherAction) {
        when (action) {
            is GifSearcherAction.OnQueryChange -> searchGifs(action.query)
            GifSearcherAction.OnLoadMore -> loadMore()
        }
    }

    private fun loadMore() {
        if (stateValue.isLoading) return

        viewModelScope.launch {
            loadGifs(stateValue.query, isNewSearch = false)
        }
    }
    private fun searchGifs(query: String) {
        setState { copy(query = query, offset = 0, gifs = emptyList()) }

        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(500)
            loadGifs(query = query, isNewSearch = true)
        }
    }

    private suspend fun loadGifs(query: String, isNewSearch: Boolean) {
        setState { copy(isLoading = true) }

        val offset = if (isNewSearch) 0 else stateValue.offset

        searchGifsUseCase(query = query, offset = offset)
            .onSuccess { newGifs ->
                setState {
                    val updatedList = if (isNewSearch) newGifs else gifs + newGifs
                    copy(
                        gifs = updatedList.distinctBy { it.id },
                        offset = offset + PAGE_SIZE
                    )
                }
            }
            .onFailure {
                sendEvent(GifSearcherEvent.NetworkError(it))
            }

        setState { copy(isLoading = false) }
    }

}