//package com.example.kotlin_crud.telegram
//
//import org.springframework.scheduling.annotation.Scheduled
//import org.springframework.stereotype.Component
//
//@Component
//class TelegramPolling(
//    private val telegramClient: TelegramClient,
//    private val messageHandler: MessageHandler
//) {
//
//    private var lastUpdateId = 0L
//
//    @Scheduled(fixedDelay = 1000) // every 3 seconds
//    fun poll() {
//        val updates = telegramClient.getUpdates(lastUpdateId + 1)
//        updates.forEach { update ->
//            messageHandler.handle(update)
//            lastUpdateId = update.update_id
//        }
//    }
//}