package com.dorianbanic.heyapp.infra.messaging

import com.dorianbanic.heyapp.domain.events.user.UserEvent
import com.dorianbanic.heyapp.domain.models.ChatParticipant
import com.dorianbanic.heyapp.infra.message_queue.MessageQueues
import com.dorianbanic.heyapp.service.ChatParticipantService
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Component

@Component
class ChatUserEventListener(
    private val chatParticipantService: ChatParticipantService
) {
    @RabbitListener(queues = [MessageQueues.CHAT_USER_EVENTS])
    fun handleUserEvent(event: UserEvent){
        when(event){
            is UserEvent.Verified -> {
                chatParticipantService.createChatParticipant(
                    chatParticipant = ChatParticipant(
                        userId = event.userId,
                        username = event.username,
                        email = event.email,
                        profilePictureUrl = null
                    )
                )
            }
            else -> Unit
        }
    }
}