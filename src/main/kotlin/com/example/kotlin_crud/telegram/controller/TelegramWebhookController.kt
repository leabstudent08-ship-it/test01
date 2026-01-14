package com.example.kotlin_crud.telegram.controller

import com.example.kotlin_crud.service.ProductService
import com.example.kotlin_crud.telegram.TelegramClient
import com.example.kotlin_crud.telegram.dto.*
import org.springframework.web.bind.annotation.*
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.YearMonth

@RestController
@RequestMapping("/webhook")
class TelegramWebhookController(
    private val telegramClient: TelegramClient,
    private val productService: ProductService
) {

    // ================= ENTRY =================

    @PostMapping
    fun onUpdate(@RequestBody update: TelegramUpdate) {

        // ---------- CALLBACK ----------
        update.callback_query?.let { callback ->
            val chatId = callback.message?.chat?.id ?: return
            val data = callback.data

            when {

                data == "MENU" -> sendMenu(chatId)
                data == "LIST" -> listProducts(chatId)
                data == "SUM" -> showSumMenu(chatId)
                data == "SUM_TOTAL" -> showTotalSum(chatId)
                data == "SUM_CUSTOM" -> showCustomMenu(chatId)

                data == "CUSTOM_DAY" -> showMonthPicker(chatId, true)
                data == "CUSTOM_MONTH" -> showMonthPicker(chatId, false)

                // DAY → MONTH
                data.startsWith("DAY_MONTH_") && !data.contains("_DAY_") -> {
                    val month = data.substringAfter("DAY_MONTH_").toInt()
                    showDayPicker(chatId, month)
                }

                // DAY → RESULT
                data.startsWith("DAY_MONTH_") && data.contains("_DAY_") -> {
                    val month = data.substringAfter("DAY_MONTH_").substringBefore("_DAY_").toInt()
                    val day = data.substringAfter("_DAY_").toInt()
                    showDayReport(chatId, month, day)
                }

                // MONTH → RESULT
                data.startsWith("MONTH_") -> {
                    val month = data.substringAfter("MONTH_").toInt()
                    showMonthReport(chatId, month)
                }
            }
            return
        }

        // ---------- MESSAGE ----------
        val message = update.message ?: return
        val chatId = message.chat.id
        val text = message.text ?: return

        when {
            text == "/menu" -> sendMenu(chatId)
            text == "/list" -> listProducts(chatId)
            text.startsWith("/findByName") -> findByName(chatId, text)
        }
    }

    // ================= MENUS =================

    private fun sendMenu(chatId: Long) {
        telegramClient.sendMessage(chatId, "📦 Menu", InlineKeyboardMarkup(
            listOf(
                listOf(
                    InlineKeyboardButton("📋 List", "LIST"),
                    InlineKeyboardButton("➕ Sum", "SUM")
                )
            )
        ))
    }

    private fun showSumMenu(chatId: Long) {
        telegramClient.sendMessage(chatId, "➕ Sum Menu", InlineKeyboardMarkup(
            listOf(
                listOf(
                    InlineKeyboardButton("📊 Total", "SUM_TOTAL"),
                    InlineKeyboardButton("🧩 Custom", "SUM_CUSTOM")
                ),
                listOf(InlineKeyboardButton("⬅ Back", "MENU"))
            )
        ))
    }

    private fun showCustomMenu(chatId: Long) {
        telegramClient.sendMessage(chatId, "🧩 Custom Report", InlineKeyboardMarkup(
            listOf(
                listOf(
                    InlineKeyboardButton("📅 Day Report", "CUSTOM_DAY"),
                    InlineKeyboardButton("🗓 Month Report", "CUSTOM_MONTH")
                ),
                listOf(InlineKeyboardButton("⬅ Back", "SUM"))
            )
        ))
    }

    // ================= PICKERS =================

    private fun showMonthPicker(chatId: Long, forDay: Boolean) {
        val prefix = if (forDay) "DAY_MONTH_" else "MONTH_"

        val rows = (1..12).chunked(4).map { row ->
            row.map { InlineKeyboardButton("Month $it", prefix + it) }
        }

        telegramClient.sendMessage(chatId, "Select month:", InlineKeyboardMarkup(
            rows + listOf(listOf(InlineKeyboardButton("⬅ Back", "SUM_CUSTOM")))
        ))
    }

    private fun showDayPicker(chatId: Long, month: Int) {
        val year = LocalDate.now().year
        val days = YearMonth.of(year, month).lengthOfMonth()

        val rows = (1..days).chunked(7).map { row ->
            row.map {
                InlineKeyboardButton(
                    it.toString(),
                    "DAY_MONTH_${month}_DAY_$it"
                )
            }
        }

        telegramClient.sendMessage(chatId, "Select day:", InlineKeyboardMarkup(
            rows + listOf(listOf(InlineKeyboardButton("⬅ Back", "CUSTOM_DAY")))
        ))
    }

    // ================= REPORT RESULTS =================

    private fun showTotalSum(chatId: Long) {
        val total = productService.getTotalPrice()
        telegramClient.sendMessage(chatId, "📊 Total price: $total")
    }

    private fun showDayReport(chatId: Long, month: Int, day: Int) {
        val year = LocalDate.now().year
        val dateTime = LocalDate.of(year, month, day).atStartOfDay()

        val sum = productService.getTotalPriceByDay(dateTime)

        telegramClient.sendMessage(
            chatId,
            "📅 Report $day/$month/$year\n💰 Total: $sum",
            InlineKeyboardMarkup(
                listOf(listOf(InlineKeyboardButton("⬅ Back", "DAY_MONTH_$month")))
            )
        )
    }

    private fun showMonthReport(chatId: Long, month: Int) {
        val year = LocalDate.now().year
        val sum = productService.getTotalPriceByMonth(year, month)

        telegramClient.sendMessage(
            chatId,
            "🗓 Monthly Report $month/$year\n💰 Total: $sum",
            InlineKeyboardMarkup(
                listOf(listOf(InlineKeyboardButton("⬅ Back", "CUSTOM_MONTH")))
            )
        )
    }

    // ================= PRODUCT =================

    private fun listProducts(chatId: Long) {
        val products = productService.findAll()
        val msg = if (products.isEmpty()) "No products"
        else products.joinToString("\n") { "• ${it.name} - ${it.price}" }
        telegramClient.sendMessage(chatId, msg)
    }

    private fun findByName(chatId: Long, text: String) {
        val name = text.removePrefix("/findByName").trim()
        if (name.isEmpty()) {
            telegramClient.sendMessage(chatId, "Usage: /findByName <name>")
            return
        }
        val products = productService.findByName(name.lowercase())
        val msg = if (products.isEmpty()) "No product found"
        else products.joinToString("\n") { "• ${it.name} - ${it.price}" }
        telegramClient.sendMessage(chatId, msg)
    }
}
