package com.example.giphysearcher.di

import com.example.giphysearcher.data.api.Api
import com.example.giphysearcher.data.repository.GifRepositoryImpl
import com.example.giphysearcher.domain.repository.GifRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule {

    @Provides
    @Singleton
    fun provideGifRepository(api: Api): GifRepository = GifRepositoryImpl(api)

}