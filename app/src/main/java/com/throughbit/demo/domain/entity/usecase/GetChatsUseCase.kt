package com.throughbit.demo.usecase

import com.throughbit.demo.domain.entity.Chat
import com.throughbit.demo.domain.entity.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetChatsUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(): Flow<List<Chat>> {
        return repository.getAllChats()
    }
}