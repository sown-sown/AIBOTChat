package com.throughbit.demo.mapper

import com.throughbit.demo.local.ChatEntity
import com.throughbit.demo.domain.entity.Chat

fun ChatEntity.toDomain(): Chat {
    return Chat(
        id = id,
        message = message,
        sender = sender,
        timestamp = timestamp
    )
}

fun Chat.toEntity(): ChatEntity {
    return ChatEntity(
        id = id,
        message = message,
        sender = sender,
        timestamp = timestamp
    )
}