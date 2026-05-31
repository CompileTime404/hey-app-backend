package com.dorianbanic.heyapp.infra.database.repositories

import com.dorianbanic.heyapp.domain.type.UserId
import com.dorianbanic.heyapp.infra.database.entities.UserEntity
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository: JpaRepository<UserEntity, UserId> {
    fun findByEmail(email: String): UserEntity?
    fun findByEmailOrUsername(email: String, username: String): UserEntity?
}