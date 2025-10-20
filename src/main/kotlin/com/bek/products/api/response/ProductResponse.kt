package com.bek.products.api.response

import com.bek.products.domain.model.Product
import java.time.LocalDateTime
import java.util.UUID

data class ProductResponse (
    val id: UUID,
    val name: String,
    val createdAt: LocalDateTime
)

fun Product.toResponse() : ProductResponse {
    return ProductResponse(
        id = requireNotNull(this.id) { "Product id is null" },
        name = this.name,
        createdAt = this.createdAt
    )
}