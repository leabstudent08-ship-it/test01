package com.example.kotlin_crud.telegram

import com.example.kotlin_crud.service.ProductService
import com.example.kotlin_crud.telegram.dto.*
import org.springframework.stereotype.Component
import com.example.kotlin_crud.telegram.dto.TelegramUpdate


@Component
class MessageHandler(
    private val productService: ProductService,
    private val telegramClient: TelegramClient
) {

    // Define command list for simplicity
    private val commands = listOf("/menu", "/sum", "/list")

    fun handle(update: TelegramUpdate) {

        // 🔘 Handle inline button click
        update.callback_query?.let { callback ->
            val chatId = callback.message?.chat?.id ?: return
            when (callback.data) {
                "LIST" -> println("List button clicked")
                "SUM" -> println("Sum button clicked")
                "HELP" -> println("Help button clicked")
            }
            return // stop further processing
        }

        // 💬 Handle normal message
        val message = update.message ?: return
        val chatId = message.chat?.id ?: return
        val text = message.text ?: return

        when (text) {
            "/menu" -> println("Send menu with buttons")
            "/list" -> println("List products")
            "/sum" -> println("Sum products")
        }
    }


    // 🔘 3️⃣ Build the inline keyboard
    private fun menuKeyboard(): InlineKeyboardMarkup {
        return InlineKeyboardMarkup(
            inline_keyboard = listOf(
                listOf(
                    InlineKeyboardButton("📋 List Products", "LIST"),
                    InlineKeyboardButton("➕ Sum Price", "SUM")
                ),
                listOf(
                    InlineKeyboardButton("❓ Help", "HELP")
                )
            )
        )
    }
}
