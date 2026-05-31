package com.dorianbanic.heyapp.api.util

import com.dorianbanic.heyapp.domain.exception.UnauthorizedException
import com.dorianbanic.heyapp.domain.type.UserId
import org.springframework.security.core.context.SecurityContextHolder

val requestUserId: UserId
    get() = SecurityContextHolder.getContext().authentication?.principal as? UserId
        ?: throw UnauthorizedException()