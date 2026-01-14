package com.example.kotlin_crud.telegram.entity

import jakarta.persistence.Entity
import jakarta.persistence.Id

@Entity
data class BotUser(

    @Id
    val telegramUserId: Long,

    val username: String? = null,
    val firstName: String? = null,
    val lastName: String? = null
)