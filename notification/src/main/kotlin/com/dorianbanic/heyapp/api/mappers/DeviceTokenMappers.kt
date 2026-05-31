package com.dorianbanic.heyapp.api.mappers

import com.dorianbanic.heyapp.api.dto.DeviceTokenDto
import com.dorianbanic.heyapp.api.dto.PlatformDto
import com.dorianbanic.heyapp.domain.model.DeviceToken

fun DeviceToken.toDeviceTokenDto(): DeviceTokenDto {
    return DeviceTokenDto(
        userId = userId,
        token = token,
        createdAt = createdAt
    )
}

fun PlatformDto.toPlatformDto(): DeviceToken.Platform {
    return when(this) {
        PlatformDto.ANDROID -> DeviceToken.Platform.ANDROID
        PlatformDto.IOS -> DeviceToken.Platform.IOS
    }
}