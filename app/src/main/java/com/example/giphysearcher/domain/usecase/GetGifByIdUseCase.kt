package com.example.giphysearcher.domain.usecase

import com.example.giphysearcher.domain.model.GifItem
import com.example.giphysearcher.domain.repository.GifRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GetGifByIdUseCase @Inject constructor(private val repository: GifRepository) {
    suspend operator fun invoke(id: String): Result<GifItem> {
        return withContext(Dispatchers.IO) {
            repository.getGifById(id)
        }
    }
}