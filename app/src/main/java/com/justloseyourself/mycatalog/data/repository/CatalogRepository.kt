package com.justloseyourself.mycatalog.data.repository

import com.justloseyourself.mycatalog.data.model.BookItem
import kotlinx.coroutines.flow.Flow

interface CatalogRepository {
    suspend fun getBooks(): List<BookItem>
    val favoriteIds: Flow<Set<String>>
    suspend fun toggleFavorite(bookId: String)
}
