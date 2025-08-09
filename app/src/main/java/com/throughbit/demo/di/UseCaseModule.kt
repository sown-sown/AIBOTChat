package com.throughbit.demo.di

import com.throughbit.demo.domain.entity.repository.ChatRepository
import com.throughbit.demo.usecase.AddChatUseCase
import com.throughbit.demo.usecase.DeleteAllChatsUseCase
import com.throughbit.demo.usecase.GenerateGeminiResponseUseCase
import com.throughbit.demo.usecase.GetChatsUseCase
import com.throughbit.demo.domain.entity.repository.GeminiRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideAddChatUseCase(repository: ChatRepository): AddChatUseCase {
        return AddChatUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetChatsUseCase(repository: ChatRepository): GetChatsUseCase {
        return GetChatsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideDeleteAllChatsUseCase(repository: ChatRepository): DeleteAllChatsUseCase {
        return DeleteAllChatsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGenerateGeminiResponseUseCase(repository: GeminiRepository): GenerateGeminiResponseUseCase {
        return GenerateGeminiResponseUseCase(repository)
    }
}
