package com.dorianbanic.heyapp.domain.model

import com.dorianbanic.heyapp.domain.type.UserId
import java.util.UUID

data class User(
    val id: UserId,
    val username: String,
    val email: String,
    val hasEmailVerified: Boolean
)
