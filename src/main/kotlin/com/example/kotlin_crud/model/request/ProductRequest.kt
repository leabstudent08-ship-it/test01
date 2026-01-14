package com.example.kotlin_crud.model.request

import com.example.kotlin_crud.model.entity.CategoryEntity
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import java.time.LocalDateTime

data class ProductRequest (
    @field:NotBlank(message = "input the name plz!")
    val name: String,

    @field:Min(value=0, message = "Price must be >=0 ")
    val price: Double,

    val categoryId: Long,

    val tagIds: List<Long>,

    val createdAt: LocalDateTime? = null
)
