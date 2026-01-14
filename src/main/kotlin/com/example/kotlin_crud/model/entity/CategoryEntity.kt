package com.example.kotlin_crud.model.entity

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table

@Entity
@Table(name = "categories")
class CategoryEntity (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var name: String,

    @OneToMany(mappedBy = "category")
    var products: MutableList<ProductEntity> = mutableListOf()

//    @OneToMany(mappedBy = "product", cascade = [CascadeType.REMOVE])
//    val product: ProductEntity

)
