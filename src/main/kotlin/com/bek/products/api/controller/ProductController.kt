package com.bek.products.api.controller

import com.bek.products.api.response.ProductResponse
import com.bek.products.api.request.CreateProductRequest
import com.bek.products.api.response.ProductListResponse
import com.bek.products.api.response.toResponse
import com.bek.products.domain.model.Product
import com.bek.products.domain.service.ProductService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/products")
class ProductController(private val productService: ProductService) {
    @CrossOrigin
    @GetMapping
    fun getProducts(): ProductListResponse {
        val products = productService.getProducts()
        return ProductListResponse(products = products.map { it.toResponse() })
    }

    @CrossOrigin
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createProduct(@RequestBody request: CreateProductRequest): ProductResponse {
        val newProduct = productService.createProduct(request.name)
        return newProduct.toResponse()
    }
}