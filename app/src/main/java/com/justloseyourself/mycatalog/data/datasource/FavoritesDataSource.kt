package com.justloseyourself.mycatalog.data.datasource

import kotlinx.coroutines.flow.Flow

interface FavoritesDataSource {
    val favoriteIds: Flow<Set<String>>
    suspend fun toggleFavorite(bookId: String)
}
