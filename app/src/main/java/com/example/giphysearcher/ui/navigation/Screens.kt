package com.example.giphysearcher.ui.navigation

import kotlinx.serialization.Serializable

sealed class Screen {
    @Serializable
    data object GifSearcherScreen: Screen()

    @Serializable
    data class GifDetailScreen(val id: String): Screen()
}