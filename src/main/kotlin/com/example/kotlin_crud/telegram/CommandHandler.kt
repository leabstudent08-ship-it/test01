package com.example.kotlin_crud.telegram
import com.example.kotlin_crud.telegram.dto.TelegramUpdate

interface CommandHandler {
    fun command(): String
    fun handle(update: TelegramUpdate)
}