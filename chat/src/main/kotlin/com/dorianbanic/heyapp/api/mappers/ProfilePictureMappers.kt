package com.dorianbanic.heyapp.api.mappers

import com.dorianbanic.heyapp.api.dto.PictureUploadResponse
import com.dorianbanic.heyapp.domain.models.ProfilePictureUploadCredentials

fun ProfilePictureUploadCredentials.toResponse(): PictureUploadResponse {
    return PictureUploadResponse(
        uploadUrl = uploadUrl,
        publicUrl = publicUrl,
        headers = headers,
        expiresAt = expiresAt
    )
}