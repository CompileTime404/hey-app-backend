package com.dorianbanic.heyapp.domain.models

import com.dorianbanic.heyapp.domain.type.ChatId
import com.dorianbanic.heyapp.domain.type.ChatMessageId
import java.time.Instant

data class ChatMessage(
    val id: ChatMessageId,
    val chatId: ChatId,
    val sender: ChatParticipant,
    val content: String,
    val createdAt: Instant,
)
