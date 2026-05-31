package com.dorianbanic.heyapp.domain.events.chat

import com.dorianbanic.heyapp.domain.events.HeyAppEvent
import com.dorianbanic.heyapp.domain.type.ChatId
import com.dorianbanic.heyapp.domain.type.UserId
import java.time.Instant
import java.util.UUID

sealed class ChatEvent(
    override val eventId: String = UUID.randomUUID().toString(),
    override val exchange: String = ChatEventsConstants.CHAT_EXCHANGE,
    override val occurredAt: Instant = Instant.now()
): HeyAppEvent {
    data class NewMessage(
        val senderId: UserId,
        val senderUsername: String,
        val recipientIds: Set<UserId>,
        val chatId: ChatId,
        val message: String,
        override val eventKey: String = ChatEventsConstants.CHAT_NEW_MESSAGE
    ): ChatEvent(), HeyAppEvent
}