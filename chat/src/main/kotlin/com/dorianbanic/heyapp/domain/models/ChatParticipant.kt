package com.dorianbanic.heyapp.domain.models

import com.dorianbanic.heyapp.domain.type.UserId

data class ChatParticipant(
    val userId: UserId,
    val username: String,
    val email: String,
    val profilePictureUrl: String?
)