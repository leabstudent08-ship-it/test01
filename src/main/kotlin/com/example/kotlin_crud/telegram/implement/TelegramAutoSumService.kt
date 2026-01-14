//package com.example.kotlin_crud.telegram.implement
//
//import com.example.kotlin_crud.service.ProductService
//import com.example.kotlin_crud.telegram.TelegramClient
//import org.springframework.scheduling.annotation.Scheduled
//import org.springframework.stereotype.Service
//
//@Service
//class TelegramAutoSumService(
//    private val productService: ProductService,
//    private val telegramClient: TelegramClient
//) {
//
//    private val chatId: Long = 123456789 // Put your Telegram chat ID here
//
//    // This method will run every 10 seconds
//    @Scheduled(fixedDelay = 10000)
//    fun sendTotalPrice() {
//        val total = productService.getTotalPrice()
//        telegramClient.sendMessage(chatId, "📊 Total Product Price: $total")
//    }
//}