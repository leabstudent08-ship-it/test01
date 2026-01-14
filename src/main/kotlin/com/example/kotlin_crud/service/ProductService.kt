package com.example.kotlin_crud.service

import com.example.kotlin_crud.exception.ResourceNotFoundException
import com.example.kotlin_crud.model.entity.ProductEntity
import com.example.kotlin_crud.model.request.ProductRequest
import com.example.kotlin_crud.repository.CategoryRepository
import com.example.kotlin_crud.repository.ProductRepository
import com.example.kotlin_crud.repository.TagRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class ProductService(
    private val productRepository: ProductRepository,
    private val categoryRepository: CategoryRepository,
    private val tagRepository: TagRepository
) {

    // CREATE PRODUCT WITH TAGS
    fun create(req: ProductRequest): ProductEntity {
        val category = categoryRepository.findById(req.categoryId)
            .orElseThrow { ResourceNotFoundException("Category ${req.categoryId} not found!") }

        // Fetch tags if provided
        val tags = if (req.tagIds.isNotEmpty()) {
            tagRepository.findAllById(req.tagIds).toMutableSet()
        } else {
            mutableSetOf()
        }

        val product = ProductEntity(
            name = req.name,
            price = req.price,
            category = category,
            tags = mutableSetOf()
        )

        // Add tags and sync bidirectional relationship
        tags.forEach { tag ->
            product.tags.add(tag)
            tag.products.add(product)
        }

        return productRepository.save(product)
    }

    // UPDATE PRODUCT WITH TAGS
    fun update(id: Long, req: ProductRequest): ProductEntity {
        val product = productRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Product $id not found!") }

        val category = categoryRepository.findById(req.categoryId)
            .orElseThrow { ResourceNotFoundException("Category ${req.categoryId} not found!") }

        product.name = req.name
        product.price = req.price
        product.category = category

        // Update tags
        val newTags = if (req.tagIds.isNotEmpty()) {
            tagRepository.findAllById(req.tagIds).toMutableSet()
        } else mutableSetOf()

        // Remove old bidirectional links
        product.tags.forEach { oldTag ->
            oldTag.products.remove(product)
        }

        // Clear old tags and add new ones
        product.tags.clear()
        newTags.forEach { tag ->
            product.tags.add(tag)
            tag.products.add(product)
        }

        return productRepository.save(product)
    }

    // FIND ALL PRODUCTS
    fun findAll(): List<ProductEntity> = productRepository.findAll()

    // FIND ONE PRODUCT
    fun findOne(id: Long): ProductEntity =
        productRepository.findById(id).orElseThrow { ResourceNotFoundException("Product $id not found!") }

    // DELETE PRODUCT
    fun delete(id: Long) {
        val product = productRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Product $id not found!") }

        // Remove product from tags before deletion
        product.tags.forEach { tag -> tag.products.remove(product) }

        productRepository.delete(product)
    }

    // OTHER METHODS (SEARCH, COUNT, SORT)
    fun findByCategory(categoryId: Long): List<ProductEntity> = productRepository.findByCategory(categoryId)
    fun findByName(name: String): List<ProductEntity> = productRepository.findByName(name)
    fun findExpensive(price: Double): List<ProductEntity> = productRepository.findExpensiveProducts(price)
    fun countProducts(categoryId: Long): Long = productRepository.countProducts(categoryId)
    fun sort(direction: String): List<ProductEntity> =
        if (direction.lowercase() == "desc") productRepository.orderByNameDesc()
        else productRepository.orderByNameAsc()

    fun getTotalPrice(): Double {
        return productRepository.sumPrice() ?: 0.0
    }

    fun getTotalPriceByDay(date: LocalDateTime): Double {
        return productRepository.sumPriceByDate(date) ?: 0.0
    }

    fun getTotalPriceByMonth(year: Int, month: Int): Double {
        return productRepository.sumPriceByMonth(year, month) ?: 0.0
    }
}

