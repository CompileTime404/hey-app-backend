package com.dorianbanic.heyapp

import com.dorianbanic.heyapp.infra.database.entities.UserEntity
import com.dorianbanic.heyapp.infra.database.repositories.UserRepository
import jakarta.annotation.PostConstruct
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling
import org.springframework.stereotype.Component

@SpringBootApplication
@EnableScheduling
class HeyappApplication

fun main(args: Array<String>) {
	runApplication<HeyappApplication>(*args)
}
