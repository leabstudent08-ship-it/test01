package com.example.kotlin_crud.model.request

class TagRequest (
    var name: String = "",
    val productIds: List<Long> = listOf()  // optional, empty by default
)