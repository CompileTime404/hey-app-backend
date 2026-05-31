package com.dorianbanic.heyapp.domain.exception

import java.lang.RuntimeException

class InvalidDeviceTokenException: RuntimeException(
    "Invalid device token."
)