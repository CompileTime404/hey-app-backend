package com.dorianbanic.heyapp.domain.event

import com.dorianbanic.heyapp.domain.type.ChatId
import com.dorianbanic.heyapp.domain.type.ChatMessageId

data class MessageDeletedEvent(
    val chatId: ChatId,
    val messageId: ChatMessageId
)
