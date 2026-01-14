package com.example.kotlin_crud.model.response

data class ProductResponse(
    val id: Long,
    val name: String,
    val price: Double,
    val categoryId: Long,
    val tagIds: List<Long> = listOf()
)