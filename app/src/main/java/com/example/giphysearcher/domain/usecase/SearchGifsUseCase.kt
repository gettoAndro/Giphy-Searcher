package com.example.giphysearcher.domain.usecase

import com.example.giphysearcher.domain.model.GifItem
import com.example.giphysearcher.domain.repository.GifRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class SearchGifsUseCase @Inject constructor(private val searchRepository: GifRepository) {
    suspend operator fun invoke(query: String, offset: Int): Result<List<GifItem>> {
        return withContext(Dispatchers.IO) {
            searchRepository.search(query, offset)
        }
    }
}