package com.example.kotlin_crud.telegram.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

data class TelegramUpdate(
    val update_id: Long,
    val message: TelegramMessage? = null,
    val callback_query: CallbackQuery? = null
)

data class TelegramMessage(
    val message_id: Long? = null,
    val from: TelegramUser? = null,
    val chat: TelegramChat,
    val text: String? = null
)

data class TelegramUser(
    val id: Long,
    val first_name: String? = null,
    val last_name: String? = null,
    val username: String? = null
)

data class TelegramChat(
    val id: Long,
    val type: String? = null   // private | group | supergroup
)

data class CallbackQuery(
    val id: String,
    val data: String,
    val message: TelegramMessage?
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class InlineKeyboardButton(
    val text: String,
    val callback_data: String
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class InlineKeyboardMarkup(
    @JsonProperty("inline_keyboard")
    val inline_keyboard: List<List<InlineKeyboardButton>>
)
