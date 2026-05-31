package com.dorianbanic.heyapp.api.dto.ws

import com.dorianbanic.heyapp.domain.type.UserId

data class ProfilePictureUpdateDto(
    val userId: UserId,
    val newUrl: String?
)
