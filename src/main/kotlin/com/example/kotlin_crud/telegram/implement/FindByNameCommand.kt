package com.example.kotlin_crud.telegram.implement

import com.example.kotlin_crud.service.ProductService
import com.example.kotlin_crud.telegram.CommandHandler
import com.example.kotlin_crud.telegram.TelegramClient
import com.example.kotlin_crud.telegram.dto.TelegramUpdate
import org.springframework.stereotype.Component

@Component
class FindByNameCommand(
    private val productService: ProductService,
    private val telegramClient: TelegramClient
) : CommandHandler {

    override fun command() = "/findByName"

    override fun handle(update: TelegramUpdate) {
        val message = update.message ?: return
        val chatId = message.chat?.id ?: return
        val text = message.text?.removePrefix("/findByName")?.trim() ?: return

        if (text.isEmpty()) {
            telegramClient.sendMessage(chatId, "Usage: /findByName <product_name>")
            return
        }

        val products = productService.findByName(text)
        val response = if (products.isEmpty()) "No product found with name: $text"
        else products.joinToString("\n") { "${it.name} - ${it.price}" }

        telegramClient.sendMessage(chatId, response)
    }
}