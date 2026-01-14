package com.example.kotlin_crud.controller

import com.example.kotlin_crud.model.request.CategoryRequest
import com.example.kotlin_crud.model.response.CategoryResponse
import com.example.kotlin_crud.model.response.ProductResponse
import com.example.kotlin_crud.service.CategoryService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/category")
class CategoryController (val categoryService: CategoryService){

    @PostMapping
    fun create(@Valid @RequestBody req: CategoryRequest): CategoryResponse{
        val saved = categoryService.create(req)

        return CategoryResponse(saved.id!!, saved.name)
    }

    @GetMapping
    fun findAll(): List<CategoryResponse>{
        return categoryService.findAll().map { CategoryResponse(it.id!!, it.name) }
    }

    @GetMapping("/{id}")
    fun findOne(@PathVariable id: Long): CategoryResponse{
        val category = categoryService.findOne(id)

        return CategoryResponse(category.id!!, category.name)
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @Valid @RequestBody req: CategoryRequest): CategoryResponse{
        val category = categoryService.update(id, req)

        return CategoryResponse(category.id!!, category.name)
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void>{
        categoryService.delete(id)

        return ResponseEntity.noContent().build()
    }

}