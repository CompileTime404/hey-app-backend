package com.dorianbanic.heyapp.domain.exception

import com.dorianbanic.heyapp.domain.type.ChatMessageId

class MessageNotFoundException(
    private val id: ChatMessageId
): RuntimeException(
    "Message with ID $id not found"
)