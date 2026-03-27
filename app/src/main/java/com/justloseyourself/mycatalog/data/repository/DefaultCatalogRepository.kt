package com.justloseyourself.mycatalog.data.repository

import com.justloseyourself.mycatalog.data.datasource.CatalogDataSource
import com.justloseyourself.mycatalog.data.datasource.FavoritesDataSource
import com.justloseyourself.mycatalog.data.model.BookItem
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultCatalogRepository @Inject constructor(
    private val catalogDataSource: CatalogDataSource,
    private val favoritesDataSource: FavoritesDataSource
) : CatalogRepository {

    // check for cache
    private var cachedBooks: List<BookItem>? = null

    override suspend fun getBooks(): List<BookItem> {
        cachedBooks?.let { return it }
        return catalogDataSource.getBooks().also { cachedBooks = it }
    }

    override val favoriteIds: Flow<Set<String>> =
        favoritesDataSource.favoriteIds

    override suspend fun toggleFavorite(bookId: String) =
        favoritesDataSource.toggleFavorite(bookId)
}
