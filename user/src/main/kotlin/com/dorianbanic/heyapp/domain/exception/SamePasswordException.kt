package com.dorianbanic.heyapp.domain.exception

class SamePasswordException: RuntimeException(
    "The new password can't be equal to the old one."
)