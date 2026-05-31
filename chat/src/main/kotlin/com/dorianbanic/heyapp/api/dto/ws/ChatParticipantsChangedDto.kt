package com.dorianbanic.heyapp.api.dto.ws

import com.dorianbanic.heyapp.domain.type.ChatId

data class ChatParticipantsChangedDto(
    val chatId: ChatId
)
