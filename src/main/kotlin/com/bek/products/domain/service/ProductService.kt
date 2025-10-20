package com.bek.products.domain.service

import com.bek.products.domain.model.Product
import com.bek.products.domain.repository.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductService(private val productRepository: ProductRepository) {
    fun getProducts() : List<Product> {
        return productRepository.findAll()
    }

    fun createProduct(name: String): Product {
        return productRepository.save(Product(name = name))
    }
}