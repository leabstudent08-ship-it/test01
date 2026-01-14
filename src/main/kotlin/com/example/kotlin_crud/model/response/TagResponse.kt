package com.example.kotlin_crud.model.response

class TagResponse(
    val id: Long,
    val name: String,
    val productIds: List<Long> = listOf(),
)