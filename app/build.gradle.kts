plugins {
	id("heyapp.spring-boot-app")
}

group = "com.dorianbanic"
version = "0.0.1-SNAPSHOT"
description = "HeyApp backend"

dependencies {
	implementation(projects.chat)
	implementation(projects.user)
	implementation(projects.notification)
	implementation(projects.common)

	implementation(libs.kotlin.reflect)
	implementation(libs.spring.boot.starter.security)

	implementation(libs.spring.boot.starter.data.jpa)
	implementation(libs.spring.boot.starter.data.redis)
	implementation(libs.spring.boot.starter.amqp)
	implementation(libs.spring.boot.starter.mail)
	runtimeOnly(libs.postgresql)

	runtimeOnly(libs.jwt.impl)
	runtimeOnly(libs.jwt.jackson)
}