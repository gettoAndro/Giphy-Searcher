package com.example.giphysearcher.data.repository

import com.example.giphysearcher.data.api.Api
import com.example.giphysearcher.data.api.mappers.toDomain
import com.example.giphysearcher.data.api.safeApiCall
import com.example.giphysearcher.domain.model.GifItem
import com.example.giphysearcher.domain.repository.GifRepository
import javax.inject.Inject

class GifRepositoryImpl @Inject constructor(private val api: Api) : GifRepository {
    override suspend fun search(q: String, offset: Int): Result<List<GifItem>> {
        return safeApiCall(
            call = {
                api.search(query = q, offset = offset)
            },
            mapper = { it.toDomain() }
        )
    }

    override suspend fun getGifById(id: String): Result<GifItem> {
        return safeApiCall(
            call = {
                api.getGifById(id)
            },
            mapper = { it.toDomain() }
        )
    }
}