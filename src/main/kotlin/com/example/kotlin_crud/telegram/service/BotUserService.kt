package com.example.kotlin_crud.telegram.service

import com.example.kotlin_crud.telegram.dto.TelegramUpdate
import com.example.kotlin_crud.telegram.entity.BotUser
import com.example.kotlin_crud.telegram.repository.BotUserRepository
import org.springframework.stereotype.Service

@Service
class BotUserService(
    private val repository: BotUserRepository
) {

    // ✅ Track a user safely
    fun track(update: TelegramUpdate) {
        val from = update.message?.from ?: return  // must check for null
        val userId = from.id

        if (!repository.existsById(userId)) {
            val user = BotUser(
                telegramUserId = userId,
                username = from.username
            )
            repository.save(user)
        }
    }

    // ✅ Count total unique users
    fun count(): Long = repository.count()
}