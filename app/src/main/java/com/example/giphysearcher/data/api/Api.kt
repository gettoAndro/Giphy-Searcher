package com.example.giphysearcher.data.api

import com.example.giphysearcher.BuildConfig
import com.example.giphysearcher.data.api.dto.GifResponse
import com.example.giphysearcher.data.api.dto.GiftsSearchResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface Api {
    @GET("v1/gifs/search")
    suspend fun search(
        @Query("api_key") apiKey: String = BuildConfig.GIPHY_API_KEY,
        @Query("q") query: String,
        @Query("limit") limit: Int = 25,
        @Query("offset") offset: Int = 0
    ): Response<GiftsSearchResponse>

    @GET("v1/gifs/{gif_id}")
    suspend fun getGifById(
        @Path("gif_id") gifId: String,
        @Query("api_key") apiKey: String = BuildConfig.GIPHY_API_KEY
    ): Response<GifResponse>
}