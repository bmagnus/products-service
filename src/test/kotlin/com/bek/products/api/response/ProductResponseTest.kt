package com.bek.products.api.response

import com.bek.products.domain.model.Product
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import java.time.LocalDateTime
import java.util.UUID
import kotlin.test.Test

class ProductResponseTest {
    @Test
    fun shouldConvertModel() {
        val expectedId = UUID.randomUUID()
        val expectedName = "test"
        val expectedCreatedAt = LocalDateTime.now()
        val product = Product(expectedId, expectedName, expectedCreatedAt)

        val convertedResponse = product.toResponse()

        convertedResponse shouldBe ProductResponse(expectedId, expectedName, expectedCreatedAt)
    }

    @Test
    fun shouldThrowWhenIdIsNull() {
        val product = Product(name = "test")

        val exception = shouldThrow<RuntimeException> {
            product.toResponse()
        }
        exception.message shouldBe "Product id is null"
    }
}