package com.dorianbanic.heyapp.domain.event

import com.dorianbanic.heyapp.domain.type.UserId

data class ProfilePictureUpdatedEvent(
    val userId: UserId,
    val newUrl: String?
)
