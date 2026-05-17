package org.example.controller

import jakarta.validation.Valid
import org.example.model.Product
import org.example.service.ProductService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/products")
class ProductController(private val productService: ProductService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody product: Product): Product = productService.create(product)

    @GetMapping
    fun findAll(): List<Product> = productService.findAll()
}
