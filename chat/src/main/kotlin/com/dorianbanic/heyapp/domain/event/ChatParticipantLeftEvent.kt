package com.dorianbanic.heyapp.domain.event

import com.dorianbanic.heyapp.domain.type.ChatId
import com.dorianbanic.heyapp.domain.type.UserId
import org.apache.catalina.User

data class ChatParticipantLeftEvent(
    val chatId: ChatId,
    val userId: UserId
)
