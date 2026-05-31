package com.dorianbanic.heyapp.infra.mappers

import com.dorianbanic.heyapp.domain.model.DeviceToken
import com.dorianbanic.heyapp.infra.database.DeviceTokenEntity

fun DeviceTokenEntity.toDeviceToken(): DeviceToken {
    return DeviceToken(
        userId = userId,
        token = token,
        platform = platform.toPlatform(),
        createdAt = createdAt,
        id = id
    )
}