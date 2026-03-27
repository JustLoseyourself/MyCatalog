package com.justloseyourself.mycatalog.feature.catalog

import com.justloseyourself.mycatalog.data.model.BookItem

sealed interface CatalogUiState {
    data object Loading : CatalogUiState
    data class Success(
        val books: List<BookItem>,
        val favoriteIds: Set<String>,
        val searchQuery: String
    ) : CatalogUiState
    data class Error(val message: String) : CatalogUiState
}
