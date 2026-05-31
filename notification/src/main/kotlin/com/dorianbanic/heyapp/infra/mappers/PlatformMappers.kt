package com.dorianbanic.heyapp.infra.mappers

import com.dorianbanic.heyapp.domain.model.DeviceToken
import com.dorianbanic.heyapp.infra.database.PlatformEntity

fun DeviceToken.Platform.toPlatform(): PlatformEntity {
    return when(this) {
        DeviceToken.Platform.ANDROID -> PlatformEntity.ANDROID
        DeviceToken.Platform.IOS -> PlatformEntity.IOS
    }
}

fun PlatformEntity.toPlatform(): DeviceToken.Platform {
    return when(this) {
        PlatformEntity.ANDROID -> DeviceToken.Platform.ANDROID
        PlatformEntity.IOS -> DeviceToken.Platform.IOS
    }
}