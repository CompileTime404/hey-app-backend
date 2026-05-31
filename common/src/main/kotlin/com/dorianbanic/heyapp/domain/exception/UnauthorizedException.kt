package com.dorianbanic.heyapp.domain.exception

class UnauthorizedException (): RuntimeException(
    "Missing auth details"
)