package com.example.giphysearcher.data.api.mappers

import com.example.giphysearcher.data.api.dto.GifResponse
import com.example.giphysearcher.data.api.dto.GiftsSearchResponse
import com.example.giphysearcher.domain.model.GifItem

fun GiftsSearchResponse.toDomain(): List<GifItem> {
    return data.map {
        GifItem(
            id = it.id,
            name = it.title,
            previewUrl = it.images.fixedWidthDownSampled.url,
            originalUrl = it.images.original.url
        )
    }
}

fun GifResponse.toDomain(): GifItem {
    return GifItem(
        id = data.id,
        name = data.title,
        previewUrl = data.images.fixedWidthDownSampled.url,
        originalUrl = data.images.original.url
    )
}