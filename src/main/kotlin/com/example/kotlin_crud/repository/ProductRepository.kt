package com.example.kotlin_crud.repository

import com.example.kotlin_crud.model.entity.ProductEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface ProductRepository : JpaRepository<ProductEntity, Long> {
    // find product by category
    @Query("SELECT p FROM ProductEntity p WHERE p.category.id = :categoryId")
    fun findByCategory(categoryId: Long): List<ProductEntity>

    // search product by name
    @Query("SELECT p FROM ProductEntity p WHERE LOWER(p.name) LIKE(CONCAT('%', :name ,'%' ))")
    fun findByName(name: String): List<ProductEntity>

    // find product with price greater than value
    @Query(value =
        """SELECT * FROM products  WHERE products.price > :price """,
        nativeQuery = true )
    fun findExpensiveProducts(price: Double): List<ProductEntity>

    // count product in one category
    @Query("SELECT COUNT(p) FROM ProductEntity p WHERE p.category.id = :categoryId")
    fun countProducts(categoryId: Long): Long

    // sort by name
    @Query("SELECT * FROM products ORDER BY products.name ASC", nativeQuery = true)
    fun orderByNameAsc(): List<ProductEntity>
    @Query("SELECT * FROM products ORDER BY products.name DESC", nativeQuery = true)
    fun orderByNameDesc(): List<ProductEntity>


    // ⭐⭐ TAG METHODS BELOW ⭐⭐

    @Query("SELECT p FROM ProductEntity p JOIN p.tags t WHERE t.id = :tagId")
    fun findByTagId(tagId: Long): List<ProductEntity>

    @Query("SELECT p FROM ProductEntity p JOIN p.tags t WHERE LOWER(t.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    fun findByTagName(name: String): List<ProductEntity>

    @Query("SELECT COUNT(p) FROM ProductEntity p JOIN p.tags t WHERE t.id = :tagId")
    fun countByTagId(tagId: Long): Long

    @Query("SELECT p FROM ProductEntity p JOIN p.tags t WHERE t.id = :tagId ORDER BY p.name ASC")
    fun findByTagIdOrderByNameAsc(tagId: Long): List<ProductEntity>

    @Query("SELECT p FROM ProductEntity p JOIN p.tags t WHERE t.id = :tagId ORDER BY p.name DESC")
    fun findByTagIdOrderByNameDesc(tagId: Long): List<ProductEntity>

    // Sum all prices
    @Query("SELECT SUM(p.price) FROM ProductEntity p")
    fun sumPrice(): Double?

    // Sum prices by day
    @Query("SELECT SUM(p.price) FROM ProductEntity p WHERE FUNCTION('DATE', p.createdAt) = :date")
    fun sumPriceByDate(date: LocalDateTime): Double?

    // Sum prices by month
    @Query(
        "SELECT SUM(p.price) FROM ProductEntity p " +
                "WHERE FUNCTION('YEAR', p.createdAt) = :year AND FUNCTION('MONTH', p.createdAt) = :month"
    )
    fun sumPriceByMonth(year: Int, month: Int): Double?
}