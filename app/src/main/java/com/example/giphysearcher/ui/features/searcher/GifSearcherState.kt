package com.example.giphysearcher.ui.features.searcher

import android.os.Parcelable
import com.example.giphysearcher.domain.model.GifItem
import kotlinx.parcelize.Parcelize

@Parcelize
data class GifSearcherState(
    val query: String = "",
    val gifs: List<GifItem> = emptyList(),
    val offset: Int = 0,
    val isLoading: Boolean = false
): Parcelable
