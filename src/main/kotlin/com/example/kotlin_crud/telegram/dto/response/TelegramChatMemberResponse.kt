package com.example.kotlin_crud.telegram.dto.response

data class TelegramChatMemberResponse(
    val ok: Boolean,
    val result: ChatMember
)

data class ChatMember(
    val status: String
)
