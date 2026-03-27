package com.justloseyourself.mycatalog.feature.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.justloseyourself.mycatalog.data.model.BookItem
import com.justloseyourself.mycatalog.data.repository.CatalogRepository
import com.justloseyourself.mycatalog.navigation.Route
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val book: BookItem, val isFavorite: Boolean) : DetailUiState
    data class Error(val message: String) : DetailUiState
}

@HiltViewModel
class BookDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: CatalogRepository
) : ViewModel() {

    private val route = savedStateHandle.toRoute<Route.Detail>()

    private val _bookResult = MutableStateFlow<Result<BookItem>?>(null)

    val uiState: StateFlow<DetailUiState> = combine(
        _bookResult, repository.favoriteIds
    ) { result, favs ->
        when {
            result == null -> DetailUiState.Loading
            result.isFailure -> DetailUiState.Error(
                result.exceptionOrNull()?.message ?: "Something went wrong"
            )
            else -> {
                val book = result.getOrThrow()
                DetailUiState.Success(book, book.id in favs)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DetailUiState.Loading)

    init { loadBook() }

    private fun loadBook() {
        viewModelScope.launch {
            _bookResult.value = try {
                val book = repository.getBooks().firstOrNull { it.id == route.bookId }
                if (book != null) Result.success(book)
                else Result.failure(IllegalArgumentException("Book ${route.bookId} not found"))
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch { repository.toggleFavorite(route.bookId) }
    }

    fun retry() {
        _bookResult.value = null
        loadBook()
    }
}
