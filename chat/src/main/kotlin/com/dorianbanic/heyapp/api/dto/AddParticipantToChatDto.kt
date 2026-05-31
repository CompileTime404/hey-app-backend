package com.dorianbanic.heyapp.api.dto

import com.dorianbanic.heyapp.domain.type.UserId
import jakarta.validation.constraints.Size

data class AddParticipantToChatDto(
    @field:Size(min = 1)
    val userIds: List<UserId>
)
