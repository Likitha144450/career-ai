package com.careerai.app.di

import com.careerai.app.data.remote.JobSearchService
import com.careerai.app.data.remote.OpenAIService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideOpenAIService(): OpenAIService = OpenAIService()

    @Provides
    @Singleton
    fun provideJobSearchService(openAIService: OpenAIService): JobSearchService =
        JobSearchService(openAIService)
}
