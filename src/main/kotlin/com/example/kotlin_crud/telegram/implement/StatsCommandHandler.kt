package com.example.kotlin_crud.telegram.implement

import com.example.kotlin_crud.telegram.CommandHandler
import com.example.kotlin_crud.telegram.dto.TelegramUpdate
import com.example.kotlin_crud.telegram.service.BotUserService
import com.example.kotlin_crud.telegram.TelegramClient
import org.springframework.stereotype.Component

@Component
class StatsCommandHandler(
    private val botUserService: BotUserService,
    private val telegramClient: TelegramClient
) : CommandHandler {

    override fun command(): String = "/stats"

    override fun handle(update: TelegramUpdate) {
        val chatId = update.message?.chat?.id ?: return
        val totalUsers = botUserService.count()
        telegramClient.sendMessage(chatId, "👥 Total bot users: $totalUsers")
    }
}