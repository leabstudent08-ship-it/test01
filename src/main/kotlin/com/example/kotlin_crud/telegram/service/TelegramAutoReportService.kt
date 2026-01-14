package com.example.kotlin_crud.telegram.service

import com.example.kotlin_crud.service.ProductService
import com.example.kotlin_crud.telegram.TelegramClient
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import java.time.LocalDate
import java.time.LocalDateTime

@Service
class TelegramAutoReportService(
    private val productService: ProductService,
    private val telegramClient: TelegramClient
) {

    // ✅ Only admins receive the report
    private val adminIds = setOf<Long>(
        1542689128L, // your Telegram ID
        7979836140L  // another admin
    )

    // 🔹 Daily report at 17:00 (5 PM)
//    @Scheduled(cron = "0 0 17 * * *") // seconds, minutes, hours, day, month, weekday
    @Scheduled(cron = "0 */10 * * * *") // every 10 mn
    fun sendDailyReport() {

        val todayStart = LocalDate.now().atStartOfDay()
        val yesterdayStart = todayStart.minusDays(1)

        val todayTotal = productService.getTotalPriceByDay(todayStart)
        val yesterdayTotal = productService.getTotalPriceByDay(yesterdayStart)

        val now = LocalDate.now()
        val monthTotal = productService.getTotalPriceByMonth(now.year, now.monthValue)

        val reportMessage = """
            📊 Daily Report (${LocalDate.now()} 17:00)

            • Yesterday: $yesterdayTotal
            • Today: $todayTotal
            • This Month: $monthTotal
        """.trimIndent()

        // Send to all admins
        adminIds.forEach { id ->
            telegramClient.sendMessage(id, reportMessage)
        }
    }
}
