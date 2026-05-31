package com.dorianbanic.heyapp.api.dto

import com.dorianbanic.heyapp.domain.type.UserId

data class UserDto(
    val id: UserId,
    val email: String,
    val username: String,
    val hasVerifiedEmail: Boolean,
)
