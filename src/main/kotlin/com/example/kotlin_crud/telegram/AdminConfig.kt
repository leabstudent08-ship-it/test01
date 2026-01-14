package com.example.kotlin_crud.telegram

import org.springframework.stereotype.Component

@Component
class AdminConfig {

    // 🔐 Put your Telegram user IDs here
    private val adminIds = setOf<Long>(
        1542689128L,
        7979836140L// <-- YOUR TELEGRAM ID
    )

    fun isAdmin(chatId: Long): Boolean {
        return adminIds.contains(chatId)
    }
}