package com.example.giphysearcher.ui.features.gif_detail

import android.os.Parcelable
import com.example.giphysearcher.domain.model.GifItem
import kotlinx.parcelize.Parcelize

@Parcelize
data class GifDetailState(
    val item: GifItem? = null,
    val isLoading: Boolean = false,
    val isError: Boolean = false
): Parcelable
