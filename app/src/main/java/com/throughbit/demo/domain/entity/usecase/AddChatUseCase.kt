package com.throughbit.demo.usecase

import com.throughbit.demo.domain.entity.Chat
import com.throughbit.demo.domain.entity.repository.ChatRepository
import javax.inject.Inject


class AddChatUseCase @Inject constructor(
    private val repository: ChatRepository
) {
    suspend operator fun invoke(chat: Chat) {
        repository.addChat(chat)
    }
}