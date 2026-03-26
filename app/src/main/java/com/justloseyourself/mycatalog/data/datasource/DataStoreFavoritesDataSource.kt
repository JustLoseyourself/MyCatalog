package com.justloseyourself.mycatalog.data.datasource

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "favorites")

@Singleton
class DataStoreFavoritesDataSource @Inject constructor(
    @ApplicationContext private val context: Context
) : FavoritesDataSource {

    private val key = stringSetPreferencesKey("favorite_ids")

    override val favoriteIds: Flow<Set<String>> =
        context.dataStore.data.map { prefs ->
            prefs[key] ?: emptySet()
        }

    override suspend fun toggleFavorite(bookId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[key] ?: emptySet()
            prefs[key] = if (bookId in current) current - bookId else current + bookId
        }
    }
}
