package com.justloseyourself.mycatalog.feature.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.justloseyourself.mycatalog.data.model.BookItem
import com.justloseyourself.mycatalog.data.repository.CatalogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val repository: CatalogRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _loadResult = MutableStateFlow<Result<List<BookItem>>?>(null)

    val uiState: StateFlow<CatalogUiState> = combine(
        _searchQuery.debounce(300), // delay to avoid lag
        repository.favoriteIds,
        _loadResult
    ) { query, favorites, loadResult ->
        when {
            loadResult == null -> CatalogUiState.Loading
            loadResult.isFailure -> CatalogUiState.Error(
                loadResult.exceptionOrNull()?.message ?: "Unknown error"
            )
            else -> {
                val allBooks = loadResult.getOrThrow()
                val filtered = if (query.isBlank()) allBooks
                else allBooks.filter { it.title.contains(query, ignoreCase = true) }
                CatalogUiState.Success(filtered, favorites, query)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), CatalogUiState.Loading)

    init {
        loadBooks()
    }

    private fun loadBooks() {
        viewModelScope.launch {
            _loadResult.value = try {
                Result.success(repository.getBooks())
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onToggleFavorite(bookId: String) {
        viewModelScope.launch { repository.toggleFavorite(bookId) }
    }

    fun retry() {
        _loadResult.value = null
        loadBooks()
    }
}
