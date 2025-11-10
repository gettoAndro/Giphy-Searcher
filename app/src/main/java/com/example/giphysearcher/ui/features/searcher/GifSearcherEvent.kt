package com.example.giphysearcher.ui.features.searcher

sealed interface GifSearcherEvent {
    data class NetworkError(val throwable: Throwable): GifSearcherEvent
}