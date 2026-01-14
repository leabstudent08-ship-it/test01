package com.example.kotlin_crud.repository

import org.springframework.stereotype.Repository
import com.example.kotlin_crud.model.entity.TagEntity
import org.springframework.data.jpa.repository.JpaRepository

@Repository
interface TagRepository: JpaRepository<TagEntity, Long> {
    // Optional: search tags by name containing keyword (case-insensitive)
    fun findByNameContainingIgnoreCase(name: String): List<TagEntity>
}