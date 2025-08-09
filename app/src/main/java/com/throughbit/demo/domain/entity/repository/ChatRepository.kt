package com.throughbit.demo.domain.entity.repository

import com.throughbit.demo.domain.entity.Chat
import kotlinx.coroutines.flow.Flow

interface ChatRepository {

    suspend fun addChat(chat: Chat)

    suspend fun getAllChats(): Flow<List<Chat>>

    suspend fun deleteAllChats()
}