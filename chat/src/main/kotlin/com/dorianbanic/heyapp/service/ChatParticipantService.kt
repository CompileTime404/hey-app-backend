package com.dorianbanic.heyapp.service

import com.dorianbanic.heyapp.domain.models.ChatParticipant
import com.dorianbanic.heyapp.domain.type.UserId
import com.dorianbanic.heyapp.infra.database.mappers.toChatParticipant
import com.dorianbanic.heyapp.infra.database.mappers.toChatParticipantEntity
import com.dorianbanic.heyapp.infra.database.repositories.ChatParticipantRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class ChatParticipantService(
    private val chatParticipantRepository: ChatParticipantRepository
) {
    fun createChatParticipant(
        chatParticipant: ChatParticipant
    ) {
        chatParticipantRepository.save(
            chatParticipant.toChatParticipantEntity()
        )
    }

    fun findChatParticipantById(userId: UserId): ChatParticipant? {
        return chatParticipantRepository.findByIdOrNull(userId)?.toChatParticipant()
    }

    fun findChatParticipantByEmailOrUsername(
        query: String
    ): ChatParticipant? {
        val normalizedQuery = query.lowercase().trim()
        return chatParticipantRepository.findByEmailOrUsername(normalizedQuery)?.toChatParticipant()
    }
}