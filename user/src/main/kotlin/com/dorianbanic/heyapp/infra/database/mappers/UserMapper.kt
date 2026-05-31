package com.dorianbanic.heyapp.infra.database.mappers

import com.dorianbanic.heyapp.domain.model.User
import com.dorianbanic.heyapp.infra.database.entities.UserEntity

fun UserEntity.toUser(): User{
    return User(
        id = id!!,
        username = username,
        email = email,
        hasEmailVerified = hasVerifiedEmail
    )
}