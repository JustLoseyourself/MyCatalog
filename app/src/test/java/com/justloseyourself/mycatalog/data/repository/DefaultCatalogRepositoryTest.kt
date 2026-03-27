package com.justloseyourself.mycatalog.data.repository

import com.justloseyourself.mycatalog.data.datasource.CatalogDataSource
import com.justloseyourself.mycatalog.data.datasource.FavoritesDataSource
import com.justloseyourself.mycatalog.data.model.BookItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class DefaultCatalogRepositoryTest {

    private lateinit var repository: DefaultCatalogRepository
    private lateinit var fakeCatalog: FakeCatalogDataSource
    private lateinit var fakeFavorites: FakeFavoritesDataSource

    @Before
    fun setup() {
        fakeCatalog = FakeCatalogDataSource()
        fakeFavorites = FakeFavoritesDataSource()
        repository = DefaultCatalogRepository(fakeCatalog, fakeFavorites)
    }

    @Test
    fun `getBooks returns items from data source`() = runTest {
        val books = repository.getBooks()
        assertEquals(2, books.size)
        assertEquals("Test Book", books[0].title)
    }

    @Test
    fun `toggleFavorite adds and removes id`() = runTest {
        repository.toggleFavorite("bk_001")
        assertTrue(repository.favoriteIds.first().contains("bk_001"))

        repository.toggleFavorite("bk_001")
        assertTrue(repository.favoriteIds.first().isEmpty())
    }

    @Test
    fun `getBooks propagates exception`() = runTest {
        fakeCatalog.shouldFail = true
        try {
            repository.getBooks()
            assertTrue("Should have thrown", false)
        } catch (e: RuntimeException) {
            assertEquals("Failed to load catalog", e.message)
        }
    }
}

private class FakeCatalogDataSource : CatalogDataSource {
    var shouldFail = false

    override suspend fun getBooks(): List<BookItem> {
        if (shouldFail) throw RuntimeException("Failed to load catalog")
        return listOf(
            BookItem("bk_001", "Test Book", "Tech", 10.0, 4.0),
            BookItem("bk_002", "Another Book", "Fiction", 15.0, 3.5)
        )
    }
}

private class FakeFavoritesDataSource : FavoritesDataSource {
    private val _favorites = MutableStateFlow<Set<String>>(emptySet())
    override val favoriteIds = _favorites

    override suspend fun toggleFavorite(bookId: String) {
        val current = _favorites.value
        _favorites.value = if (bookId in current) current - bookId else current + bookId
    }
}
