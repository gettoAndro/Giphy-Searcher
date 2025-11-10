package com.example.giphysearcher.data.api.dto

import com.google.gson.annotations.SerializedName

data class GiftsSearchResponse(
    val data: List<GifDto>
)

data class GifDto(
    val id: String,
    val title: String,
    val images: Images
)

data class Images(
    @SerializedName("fixed_width") val fixedWidth: ImageInfo,
    @SerializedName("fixed_width_downsampled") val fixedWidthDownSampled: ImageInfo,
    val original: ImageInfo
)

data class ImageInfo(
    val url: String,
    val width: String?,
    val height: String?
)
