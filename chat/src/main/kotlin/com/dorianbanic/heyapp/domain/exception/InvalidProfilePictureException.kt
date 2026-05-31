package com.dorianbanic.heyapp.domain.exception

class InvalidProfilePictureException(
    override val message: String?
): RuntimeException(
    message ?: "Invalid profile picture data"
)