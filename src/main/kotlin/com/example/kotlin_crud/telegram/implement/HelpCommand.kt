package com.example.kotlin_crud.telegram.implement

import com.example.kotlin_crud.telegram.CommandHandler
import com.example.kotlin_crud.telegram.TelegramClient
import com.example.kotlin_crud.telegram.dto.TelegramUpdate
import org.springframework.stereotype.Component

@Component
class HelpCommand(
    private val telegramClient: TelegramClient
) : CommandHandler {

    override fun command() = "/help"

    override fun handle(update: TelegramUpdate) {
        val chatId = update.message?.chat?.id ?: return

        val helpMessage = """
            🛠 Commands available:
            
            /menu - Show menu with buttons
            /list - List all products
            /sum - Show total price of all products
            /findByName <name> - Search product by name
            /stats - Show total bot users
            /help - Show this help message
        """.trimIndent()

        telegramClient.sendMessage(chatId, helpMessage)
    }
}