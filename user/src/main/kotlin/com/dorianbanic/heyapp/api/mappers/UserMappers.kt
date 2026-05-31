package com.dorianbanic.heyapp.api.mappers

import com.dorianbanic.heyapp.api.dto.AuthenticatedUserDto
import com.dorianbanic.heyapp.api.dto.UserDto
import com.dorianbanic.heyapp.domain.model.AuthenticatedUser
import com.dorianbanic.heyapp.domain.model.User

fun AuthenticatedUser.toAuthenticatedUserDto(): AuthenticatedUserDto {
    return AuthenticatedUserDto(
        user = user.toUserDto(),
        accessToken = accessToken,
        refreshToken = refreshToken
    )
}

fun User.toUserDto(): UserDto{
    return UserDto(
        id = id,
        email = email,
        username = username,
        hasVerifiedEmail = hasEmailVerified
    )
}