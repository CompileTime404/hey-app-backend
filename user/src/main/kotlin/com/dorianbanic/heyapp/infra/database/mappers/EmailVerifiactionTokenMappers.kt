package com.dorianbanic.heyapp.infra.database.mappers

import com.dorianbanic.heyapp.domain.model.EmailVerificationToken
import com.dorianbanic.heyapp.infra.database.entities.EmailVerificationTokenEntity

fun EmailVerificationTokenEntity.toEmailVerificationToken(): EmailVerificationToken {
    return EmailVerificationToken(
        id = id,
        token = token,
        user = user.toUser()
    )
}