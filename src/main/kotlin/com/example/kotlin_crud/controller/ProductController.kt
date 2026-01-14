package com.example.kotlin_crud.controller

import com.example.kotlin_crud.model.request.ProductRequest
import com.example.kotlin_crud.model.response.ProductResponse
import com.example.kotlin_crud.service.ProductService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
//import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/products")
class ProductController(private val productService: ProductService) {

    @PostMapping
//    @PreAuthorize("hasRole('CASHIER')")
    fun create(@Valid @RequestBody req: ProductRequest): ProductResponse {
        val res = productService.create(req)

        return ProductResponse(
            id = res.id!!,
            name = res.name,
            price = res.price,
            categoryId = res.category!!.id!!,
            tagIds = res.tags.map { it.id!! }
        )
    }

    @PutMapping("/{id}/approve")
//    @PreAuthorize("hasRole('MANAGER')")
    fun approve() = "Approve product"

    @GetMapping
    fun findAll(): List<ProductResponse> {
        return productService.findAll().map { product ->
            ProductResponse(
                product.id!!,
                product.name,
                product.price,
                product.category!!.id!!,
                tagIds = product.tags.map { it.id!! }
            )
        }
    }

    @GetMapping("/{id}")
    fun findOne(@PathVariable id: Long): ProductResponse {
        val product = productService.findOne(id)
        return ProductResponse(
            product.id!!,
            product.name,
            product.price,
            product.category!!.id!!,
            tagIds = product.tags.map { it.id!! }
        )
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @Valid @RequestBody req: ProductRequest): ProductResponse {
        val res = productService.update(id, req)
        return ProductResponse(
            res.id!!,
            res.name,
            res.price,
            res.category!!.id!!,
            tagIds = res.tags.map { it.id!! }
        )
    }

    @DeleteMapping("/{id}")
//    @PreAuthorize("hasRole('ADMIN')")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        productService.delete(id)
        return ResponseEntity.noContent().build()
    }

    @GetMapping("/category/{id}")
    fun findByCategory(@PathVariable id: Long): List<ProductResponse> {
        return productService.findByCategory(id).map { p ->
            ProductResponse(
                p.id!!,
                p.name,
                p.price,
                p.category!!.id!!,
                tagIds = p.tags.map { it.id!! }
            )
        }
    }

    @GetMapping("/search")
    fun search(@RequestParam name: String): List<ProductResponse> {
        return productService.findByName(name).map { p ->
            ProductResponse(
                p.id!!,
                p.name,
                p.price,
                p.category!!.id!!,
                tagIds = p.tags.map { it.id!! }
            )
        }
    }

    @GetMapping("/expensive")
    fun expensive(@RequestParam price: Double): List<ProductResponse> {
        return productService.findExpensive(price).map { p ->
            ProductResponse(
                p.id!!,
                p.name,
                p.price,
                p.category!!.id!!,
                tagIds = p.tags.map { it.id!! }
            )
        }
    }

    @GetMapping("/count/{id}")
    fun count(@PathVariable id: Long) = productService.countProducts(id)

    @GetMapping("/sort")
    fun orderByName(@RequestParam direction: String): List<ProductResponse> {
        return productService.sort(direction).map { p ->
            ProductResponse(
                p.id!!,
                p.name,
                p.price,
                p.category!!.id!!,
                tagIds = p.tags.map { it.id!! }
            )
        }
    }
}




//@RestController
//@RequestMapping("/api/products")
//class ProductController(private val productService: ProductService) {
//
//    @PostMapping
//    fun create(@Valid @RequestBody req: ProductRequest): ProductResponse{
//        val res = productService.create(req)
//
//        return ProductResponse(
//            res.id!!,
//            res.name, res.price,
//            res.category!!.id!!,
//            res.tags.map { it.name}
//        )
//    }
//
//    @GetMapping
//    fun findAll(): List<ProductResponse>{
//        return productService.findAll().map { ProductResponse(it.id!!, it.name, it.price, it.category!!.id!!) }
//    }
//
//    @GetMapping("/{id}")
//    fun findOne(@PathVariable id: Long): ProductResponse{
//        val product = productService.findOne(id)
//
//        return ProductResponse(product.id!!,product.name, product.price, product.category!!.id!!)
//    }
//
//    @PutMapping("/{id}")
//    fun update(@Valid @PathVariable id: Long, @RequestBody req: ProductRequest): ProductResponse{
//        val res = productService.update(id,req)
//
//        return ProductResponse(res.id!!, res.name,res.price,res.category!!.id!!)
//    }
//
//    @DeleteMapping("/{id}")
//    fun delete(@PathVariable id: Long): ResponseEntity<Void>{
//        productService.delete(id)
//
//        return ResponseEntity.noContent().build()
//    }
//// error
////    @GetMapping("/category/{id}")
////    fun findByCategory(@PathVariable id: Long): List<ProductResponse>{
////        return productService.findByCategory(id)
////    }
////    @GetMapping("/category/{id}")
////    fun findByCategory(@PathVariable id: Long) =
////        productService.findByCategory(id)
////@GetMapping("/category/{id}")
////fun findByCategory(@PathVariable id: Long): List<ProductEntity>{
////    return productService.findByCategory(id)
////}
//    @GetMapping("/category/{id}")
//    fun findByCategory(@PathVariable id: Long): List<ProductResponse> {
//        return productService.findByCategory(id).map { product ->
//            ProductResponse(
//                id = product.id!!,
//                name = product.name,
//                price = product.price,
//                categoryId = product.category!!.id!!
//            )
//        }
//    }
//
//
//    @GetMapping("/search")
//    fun search(@RequestParam name: String): List<ProductResponse> {
//        return productService.findByName(name).map { product ->
//            ProductResponse(
//                id = product.id!!,
//                name = product.name,
//                price = product.price,
//                categoryId = product.category!!.id!!
//            )
//        }
//    }
////    @GetMapping("/expensive")
////    fun expensive(@RequestParam price: Double) =
////        productService.findExpensive(price)
//
//    @GetMapping("/expensive")
//    fun expensive(price: Double): List<ProductResponse>{
//        return productService.findExpensive(price).map { product ->
//            ProductResponse(
//                id = product.id!!,
//                name = product.name,
//                price = product.price,
//                categoryId = product.category!!.id!!
//            )
//        }
//    }
//
//    @GetMapping("/count/{id}")
//    fun count(@PathVariable id: Long): Long {
//        return productService.countProducts(id)
//    }
//
//    @GetMapping("/sort")
//    fun orderByName(@RequestParam direction: String): List<ProductResponse>{
//        return productService.sort(direction).map { product ->
//            ProductResponse(
//                id = product.id!!,
//                name = product.name,
//                price = product.price,
//                categoryId = product.category!!.id!!
//            )
//        }
//    }
//
//}