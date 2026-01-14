package com.example.kotlin_crud.telegram.implement

import com.example.kotlin_crud.telegram.dto.TelegramUpdate
import com.example.kotlin_crud.service.ProductService
import com.example.kotlin_crud.telegram.CommandHandler
import com.example.kotlin_crud.telegram.TelegramClient
import org.springframework.stereotype.Component

@Component
class ListCommand(
    private val productService: ProductService,
    private val telegramClient: TelegramClient
) : CommandHandler {

    override fun command() = "/list"

    override fun handle(update: TelegramUpdate) {
        val chatId = update.message?.chat?.id ?: return

        val products = productService.findAll()

        val msg = if (products.isEmpty()) {
            "📦 No products found"
        } else {
            products.joinToString("\n") {
                "• ${it.name} - $${it.price}"
            }
        }

        telegramClient.sendMessage(chatId, msg)
    }

}
