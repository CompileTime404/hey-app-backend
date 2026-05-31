package com.dorianbanic.heyapp.api.dto.ws

import com.dorianbanic.heyapp.domain.type.ChatId
import com.dorianbanic.heyapp.domain.type.ChatMessageId

data class SendMessageDto(
    val chatId: ChatId,
    val content: String,
    val messageId: ChatMessageId? = null
)
