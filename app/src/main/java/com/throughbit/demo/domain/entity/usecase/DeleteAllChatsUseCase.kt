package com.throughbit.demo.usecase

import com.throughbit.demo.domain.entity.repository.ChatRepository
import javax.inject.Inject

class DeleteAllChatsUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke() {
        repository.deleteAllChats()
    }
}
