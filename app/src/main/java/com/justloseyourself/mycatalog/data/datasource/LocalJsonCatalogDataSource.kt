package com.justloseyourself.mycatalog.data.datasource

import android.content.Context
import com.justloseyourself.mycatalog.R
import com.justloseyourself.mycatalog.data.model.BookItem
import com.justloseyourself.mycatalog.data.model.CatalogResponse
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalJsonCatalogDataSource @Inject constructor(
    @ApplicationContext private val context: Context
) : CatalogDataSource {

    // can be serialname
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun getBooks(): List<BookItem> = withContext(Dispatchers.IO) {
        val raw = context.resources.openRawResource(R.raw.catalog)
            .bufferedReader()
            .use { it.readText() }
        json.decodeFromString<CatalogResponse>(raw).items
    }
}
