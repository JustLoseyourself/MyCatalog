package com.justloseyourself.mycatalog.data.datasource

import com.justloseyourself.mycatalog.data.model.BookItem

interface CatalogDataSource {
    suspend fun getBooks(): List<BookItem>
}
