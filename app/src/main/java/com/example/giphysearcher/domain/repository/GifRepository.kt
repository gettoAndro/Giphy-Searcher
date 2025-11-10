package com.example.giphysearcher.domain.repository

import com.example.giphysearcher.domain.model.GifItem

interface GifRepository {
    suspend fun search(q: String, offset: Int): Result<List<GifItem>>
    suspend fun getGifById(id: String): Result<GifItem>
}