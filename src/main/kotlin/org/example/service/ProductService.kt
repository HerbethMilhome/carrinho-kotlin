package org.example.service

import org.example.exception.ResourceNotFoundException
import org.example.model.Product
import org.example.repository.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductService(private val productRepository: ProductRepository) {

    fun findAll(): List<Product> = productRepository.findAll()

    fun findById(id: Long): Product = productRepository.findById(id)
        .orElseThrow { ResourceNotFoundException("Product not found with id: $id") }

    fun create(product: Product): Product = productRepository.save(product)
}
