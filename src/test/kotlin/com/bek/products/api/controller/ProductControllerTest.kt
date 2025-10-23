package com.bek.products.api.controller

import com.bek.products.domain.model.Product
import com.bek.products.domain.service.ProductService
import com.fasterxml.jackson.databind.ObjectMapper
import com.ninjasquad.springmockk.MockkBean
import io.mockk.every
import org.hamcrest.Matchers.equalTo
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post
import java.time.LocalDateTime
import java.util.UUID
import kotlin.test.Test

@WebMvcTest
@AutoConfigureMockMvc
class ProductControllerTest {
    @Autowired
    lateinit var mvc: MockMvc
    @Autowired
    lateinit var objectMapper: ObjectMapper

    @MockkBean
    lateinit var productService: ProductService

    val createdAt = LocalDateTime.of(2025, 1, 1, 12, 1,1)

    @Test
    fun shouldReturn200WithProductList() {
        val testProduct = Product(id = UUID.randomUUID(), name = "test", createdAt)
        every { productService.getProducts() } returns listOf(testProduct)

        mvc.get("/api/products") {
            contentType = MediaType.APPLICATION_JSON
        }.andExpect {
            status { isOk() }
            content { contentTypeCompatibleWith(MediaType.APPLICATION_JSON) }
            jsonPath("$.products.length()", equalTo(1))
            jsonPath("$.products[0].id", equalTo(testProduct.id.toString()))
            jsonPath("$.products[0].name", equalTo("test"))
            jsonPath("$.products[0].createdAt", equalTo(createdAt.toString()))
        }
    }

    @Test
    fun shouldReturn201WithCreatedProduct() {
        val testProduct = Product(id = UUID.randomUUID(), name = "test", createdAt = createdAt)
        every { productService.createProduct("test") } returns testProduct

        val body = mapOf("name" to "test")

        mvc.post("/api/products") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsBytes(body)
        }.andExpect {
            status { isCreated() }
            content { contentTypeCompatibleWith(MediaType.APPLICATION_JSON) }
            jsonPath("$.id", equalTo(testProduct.id.toString()))
            jsonPath("$.name", equalTo("test"))
            jsonPath("$.createdAt", equalTo(createdAt.toString()))
        }
    }

}