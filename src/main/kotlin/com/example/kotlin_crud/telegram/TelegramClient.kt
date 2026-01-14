package com.example.kotlin_crud.telegram

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import org.springframework.web.client.RestTemplate

@Component
class TelegramClient(
    @Value("\${telegram.bot.token}") private val token: String
) {

    private val rest = RestTemplate()
    private val baseUrl = "https://api.telegram.org/bot$token"

    fun sendMessage(chatId: Long, text: String) {
        val url = "$baseUrl/sendMessage"
        val body = mapOf(
            "chat_id" to chatId,
            "text" to text
        )
        rest.postForObject(url, body, String::class.java)
    }

    fun sendMessage(chatId: Long, text: String, keyboard: Any) {
        val url = "$baseUrl/sendMessage"
        val body = mapOf(
            "chat_id" to chatId,
            "text" to text,
            "reply_markup" to keyboard
        )
        rest.postForObject(url, body, String::class.java)
    }
}
