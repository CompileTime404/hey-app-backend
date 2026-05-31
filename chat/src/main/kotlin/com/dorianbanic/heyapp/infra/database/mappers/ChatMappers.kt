package com.dorianbanic.heyapp.infra.database.mappers

import com.dorianbanic.heyapp.domain.models.Chat
import com.dorianbanic.heyapp.domain.models.ChatMessage
import com.dorianbanic.heyapp.domain.models.ChatParticipant
import com.dorianbanic.heyapp.infra.database.entities.ChatEntity
import com.dorianbanic.heyapp.infra.database.entities.ChatMessageEntity
import com.dorianbanic.heyapp.infra.database.entities.ChatParticipantEntity

fun ChatEntity.toChat(lastMessage: ChatMessage? = null): Chat{
    return Chat(
        id = id!!,
        participants = participants.map{
            it.toChatParticipant()
        }.toSet(),
        creator = creator.toChatParticipant(),
        lastActivityAt = lastMessage?.createdAt ?: createdAt,
        createdAt = createdAt,
        lastMessage = lastMessage
    )
}

fun ChatParticipantEntity.toChatParticipant(): ChatParticipant{
    return ChatParticipant(
        userId = userId,
        username = username,
        email = email,
        profilePictureUrl = profilePictureUrl
    )
}

fun ChatParticipant.toChatParticipantEntity(): ChatParticipantEntity{
    return ChatParticipantEntity(
        userId = userId,
        username = username,
        email = email,
        profilePictureUrl = profilePictureUrl
    )
}

fun ChatMessageEntity.toChatMessage(): ChatMessage {
    return ChatMessage(
        id = id!!,
        chatId = chatId,
        sender = sender.toChatParticipant(),
        content = content,
        createdAt = createdAt
    )
}