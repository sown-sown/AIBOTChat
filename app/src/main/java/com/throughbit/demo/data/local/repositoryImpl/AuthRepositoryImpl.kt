package com.throughbit.demo.repositoryImpl

import com.throughbit.demo.local.ChatDao
import com.throughbit.demo.mapper.toDomain
import com.throughbit.demo.mapper.toEntity
import com.throughbit.demo.domain.entity.Chat
import com.throughbit.demo.domain.entity.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ChatRepositoryImpl @Inject constructor(
    private val chatDao: ChatDao
) : ChatRepository {

    override suspend fun addChat(chat: Chat) {
        chatDao.insertChat(chat.toEntity())
    }

    override suspend fun getAllChats(): Flow<List<Chat>> {
        return chatDao.getAllChats().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun deleteAllChats() {
        chatDao.deleteAllChats()
    }
}