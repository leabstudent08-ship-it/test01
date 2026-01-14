//package com.example.kotlin_crud.telegram
//
//import org.springframework.scheduling.annotation.Scheduled
//import org.springframework.stereotype.Service
//
//@Service
//class TelegramPollingService(
//    private val telegramClient: TelegramClient,
//    private val messageHandler: MessageHandler
//) {
//
//    // Keep track of last update ID to avoid processing duplicates
//    private var lastUpdateId: Long = 0
//
//    // Run every 2 seconds (2000ms)
//    @Scheduled(fixedDelay = 2000)
//    fun pollUpdates() {
//        try {
//            val updates = telegramClient.getUpdates(lastUpdateId + 1)
//            updates.forEach { update ->
//                messageHandler.handle(update)
//                lastUpdateId = update.update_id  // update lastUpdateId
//            }
//        } catch (e: Exception) {
//            println("Error polling Telegram: ${e.message}")
//        }
//    }
//}