package com.dorianbanic.heyapp.infra.database

import com.dorianbanic.heyapp.domain.type.UserId
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.transaction.annotation.Transactional

interface DeviceTokenRepository: JpaRepository<DeviceTokenEntity, Long> {
    fun findByUserIdIn(userIds: List<UserId>): List<DeviceTokenEntity>
    fun findByToken(token: String): DeviceTokenEntity?

    @Modifying
    @Transactional
    @Query("DELETE FROM DeviceTokenEntity d WHERE d.token = :token")
    fun deleteByToken(@Param("token") token: String): Int
}