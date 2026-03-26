package com.justloseyourself.mycatalog.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CatalogResponse(
    val updatedAt: String,
    val items: List<BookItem>
)

@Serializable
data class BookItem(
    val id: String,
    val title: String,
    val category: String,
    val price: Double,
    val rating: Double
)
