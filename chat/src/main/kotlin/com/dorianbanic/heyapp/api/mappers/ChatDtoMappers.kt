package com.dorianbanic.heyapp.api.mappers

import com.dorianbanic.heyapp.api.dto.ChatDto
import com.dorianbanic.heyapp.api.dto.ChatMessageDto
import com.dorianbanic.heyapp.api.dto.ChatParticipantDto
import com.dorianbanic.heyapp.domain.models.Chat
import com.dorianbanic.heyapp.domain.models.ChatMessage
import com.dorianbanic.heyapp.domain.models.ChatParticipant

fun Chat.toChatDto(): ChatDto{
    return ChatDto(
        id = id,
        participants = participants.map {
            it.toChatParticipantDto()
        },
        lastActivityAt = lastActivityAt,
        lastMessage = lastMessage?.toChatMessageDto(),
        creator = creator.toChatParticipantDto()
    )
}

fun ChatMessage.toChatMessageDto(): ChatMessageDto{
    return ChatMessageDto(
        id = id,
        chatId = chatId,
        content = content,
        createdAt = createdAt,
        senderId = sender.userId
    )
}

fun ChatParticipant.toChatParticipantDto(): ChatParticipantDto{
    return ChatParticipantDto(
        userId = userId,
        username = username,
        email = email,
        profilePictureUrl = profilePictureUrl
    )
}