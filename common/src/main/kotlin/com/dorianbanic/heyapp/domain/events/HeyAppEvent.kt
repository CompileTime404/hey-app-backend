package com.dorianbanic.heyapp.domain.events

import java.time.Instant

interface HeyAppEvent {
    val eventId: String
    val eventKey: String
    val occurredAt: Instant
    val exchange: String
}