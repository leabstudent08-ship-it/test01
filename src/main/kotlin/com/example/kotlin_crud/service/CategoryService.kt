package com.example.kotlin_crud.service

import com.example.kotlin_crud.exception.ResourceNotFoundException
import com.example.kotlin_crud.model.entity.CategoryEntity
import com.example.kotlin_crud.model.entity.ProductEntity
import com.example.kotlin_crud.model.request.CategoryRequest
import com.example.kotlin_crud.model.response.CategoryResponse
import com.example.kotlin_crud.repository.CategoryRepository
import org.springframework.stereotype.Service

@Service
class CategoryService(private val categoryRepository: CategoryRepository){

    fun create(req: CategoryRequest): CategoryEntity{
        val category = CategoryEntity(
            name = req.name
        )

        return categoryRepository.save(category)
    }

    fun findAll(): List<CategoryEntity>{
        return categoryRepository.findAll()
    }

    fun findOne(id: Long): CategoryEntity{
        return categoryRepository.findById(id).orElseThrow{ ResourceNotFoundException("Category $id not found!") }
    }

    fun update(id: Long, req: CategoryRequest): CategoryEntity{
        val category = findOne(id)
        category.name = req.name

        return categoryRepository.save(category)
    }

    fun delete(id: Long){
        if (!categoryRepository.existsById(id)){
            throw ResourceNotFoundException("Category $id not found!")
        } else categoryRepository.deleteById(id)
    }
}
