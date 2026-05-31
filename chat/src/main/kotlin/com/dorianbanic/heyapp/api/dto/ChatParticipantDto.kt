package com.dorianbanic.heyapp.api.dto

import com.dorianbanic.heyapp.domain.type.UserId

data class ChatParticipantDto(
    val userId: UserId,
    val username: String,
    val email: String,
    val profilePictureUrl: String?
)
