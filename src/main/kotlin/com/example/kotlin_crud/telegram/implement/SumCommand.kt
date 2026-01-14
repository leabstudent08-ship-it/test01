package com.example.kotlin_crud.telegram.implement

import com.example.kotlin_crud.service.ProductService
import com.example.kotlin_crud.telegram.CommandHandler
import com.example.kotlin_crud.telegram.TelegramClient
import com.example.kotlin_crud.telegram.dto.TelegramUpdate
import org.springframework.stereotype.Component

@Component
class SumCommand(
    private val productService: ProductService,
    private val telegramClient: TelegramClient
) : CommandHandler {

    override fun command() = "/sum"

    override fun handle(update: TelegramUpdate) {
        val chatId = update.message?.chat?.id ?: return

        val total = productService.getTotalPrice()

        telegramClient.sendMessage(
            chatId,
            "📊 Total product price: $total"
        )
    }

}