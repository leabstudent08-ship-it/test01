package com.example.kotlin_crud.service

import com.example.kotlin_crud.exception.ResourceNotFoundException
import com.example.kotlin_crud.model.entity.TagEntity
import com.example.kotlin_crud.model.request.TagRequest
import com.example.kotlin_crud.repository.ProductRepository
import com.example.kotlin_crud.repository.TagRepository
import org.springframework.stereotype.Service

@Service
class TagService(
    private val tagRepository: TagRepository,
    private val productRepository: ProductRepository
) {

    // CREATE
    fun create(req: TagRequest): TagEntity {
        val products = if (req.productIds.isNotEmpty()) {
            productRepository.findAllById(req.productIds).toMutableSet()
        } else {
            mutableSetOf()
        }

        val tag = TagEntity(name = req.name)
        // Add tag to product's tags (OWNING SIDE)
        for (product in products) {
            product.tags.add(tag)
        }
        // Add products to tag
        tag.products = products

        return tagRepository.save(tag)
    }

    // FIND ALL
    fun findAll(): List<TagEntity> {
        return tagRepository.findAll()
    }

    // FIND ONE
    fun findOne(id: Long): TagEntity {
        return tagRepository.findById(id).orElseThrow { ResourceNotFoundException("Tag $id not found!") }
    }

    // UPDATE
    fun update(id: Long, req: TagRequest): TagEntity {
        val tag = findOne(id)
        val products = if (req.productIds.isNotEmpty()) {
            productRepository.findAllById(req.productIds).toMutableSet()
        } else {
            mutableSetOf()
        }

        tag.name = req.name
        tag.products = products
        // Update product tags
        for (product in products) {
            product.tags.add(tag)
        }

        return tagRepository.save(tag)
    }

    // DELETE
    fun delete(id: Long) {
        if (!tagRepository.existsById(id)) {
            throw ResourceNotFoundException("Tag $id not found!")
        }
        tagRepository.deleteById(id)
    }

    // OPTIONAL: SORT by name
    fun sort(direction: String): List<TagEntity> {
        return if (direction.lowercase() == "desc") {
            tagRepository.findAll().sortedByDescending { it.name }
        } else {
            tagRepository.findAll().sortedBy { it.name }
        }
    }

    // OPTIONAL: SEARCH by name
    fun search(name: String): List<TagEntity> {
        return tagRepository.findByNameContainingIgnoreCase(name)
    }
}
