package com.bek.products.domain.service

import com.bek.products.domain.model.Product
import com.bek.products.domain.repository.ProductRepository
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.BeforeEach
import java.time.LocalDateTime
import java.util.UUID
import kotlin.test.Test

class ProductServiceTest {
    val productRepository: ProductRepository = mockk()

    lateinit var service: ProductService

    @BeforeEach
    fun setUp() {
        service = ProductService(productRepository)
    }

    @Test
    fun shouldGetProducts() {
        val expectedProducts = listOf(Product(UUID.randomUUID(), "test", LocalDateTime.now()))
        every { productRepository.findAll() } returns
                expectedProducts

        val products = service.getProducts()

        products shouldBe expectedProducts
    }

    @Test
    fun shouldCreateProduct() {
        val expectedProduct = Product(UUID.randomUUID(), "test", LocalDateTime.now())
        every { productRepository.save(any()) } returns expectedProduct

        val product = service.createProduct("test")

        product shouldBe expectedProduct
    }

}