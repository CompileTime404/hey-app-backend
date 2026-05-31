package com.dorianbanic.heyapp.domain.exception

import com.dorianbanic.heyapp.domain.type.UserId

class ChatParticipantNotFoundException(
    private val id: UserId
): RuntimeException(
    "The chat participant with the ID $id was not found"
)