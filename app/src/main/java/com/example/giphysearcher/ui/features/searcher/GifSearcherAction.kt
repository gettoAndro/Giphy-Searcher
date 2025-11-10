package com.example.giphysearcher.ui.features.searcher

sealed interface GifSearcherAction {
    data class OnQueryChange(val query: String): GifSearcherAction
    data object OnLoadMore: GifSearcherAction
}