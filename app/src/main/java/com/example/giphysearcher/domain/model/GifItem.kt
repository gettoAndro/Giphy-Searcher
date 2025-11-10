package com.example.giphysearcher.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class GifItem(
    val id: String,
    val name: String,
    val previewUrl: String,
    val originalUrl: String
) : Parcelable
