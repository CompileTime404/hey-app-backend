package com.dorianbanic.heyapp.api.dto

import com.dorianbanic.heyapp.domain.type.UserId
import java.time.Instant

data class DeviceTokenDto(
    val userId: UserId,
    val token: String,
    val createdAt: Instant
)
