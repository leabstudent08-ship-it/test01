package com.example.kotlin_crud.controller

import com.example.kotlin_crud.model.request.TagRequest
import com.example.kotlin_crud.model.response.TagResponse
import com.example.kotlin_crud.service.TagService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/tags")
class TagController(private val tagService: TagService) {

    @PostMapping
    fun create(@Valid @RequestBody req: TagRequest): TagResponse {
        val res = tagService.create(req)
        return TagResponse(res.id!!, res.name, res.products.map { it.id!! })
    }

    @GetMapping
    fun findAll(): List<TagResponse> {
        return tagService.findAll().map { TagResponse(it.id!!, it.name, it.products.map { p -> p.id!! }) }
    }

    @GetMapping("/{id}")
    fun findOne(@PathVariable id: Long): TagResponse {
        val res = tagService.findOne(id)
        return TagResponse(res.id!!, res.name, res.products.map { it.id!! })
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @Valid @RequestBody req: TagRequest): TagResponse {
        val res = tagService.update(id, req)
        return TagResponse(res.id!!, res.name, res.products.map { it.id!! })
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) {
        tagService.delete(id)
    }

    @GetMapping("/sort")
    fun sort(@RequestParam direction: String): List<TagResponse> {
        return tagService.sort(direction).map { TagResponse(it.id!!, it.name, it.products.map { p -> p.id!! }) }
    }

    @GetMapping("/search")
    fun search(@RequestParam name: String): List<TagResponse> {
        return tagService.search(name).map { TagResponse(it.id!!, it.name, it.products.map { p -> p.id!! }) }
    }
}
