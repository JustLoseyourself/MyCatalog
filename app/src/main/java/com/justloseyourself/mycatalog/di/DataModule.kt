package com.justloseyourself.mycatalog.di

import com.justloseyourself.mycatalog.data.datasource.CatalogDataSource
import com.justloseyourself.mycatalog.data.datasource.DataStoreFavoritesDataSource
import com.justloseyourself.mycatalog.data.datasource.FavoritesDataSource
import com.justloseyourself.mycatalog.data.datasource.LocalJsonCatalogDataSource
import com.justloseyourself.mycatalog.data.repository.CatalogRepository
import com.justloseyourself.mycatalog.data.repository.DefaultCatalogRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    abstract fun bindCatalogDataSource(
        impl: LocalJsonCatalogDataSource
    ): CatalogDataSource

    @Binds
    abstract fun bindFavoritesDataSource(
        impl: DataStoreFavoritesDataSource
    ): FavoritesDataSource

    @Binds
    abstract fun bindCatalogRepository(
        impl: DefaultCatalogRepository
    ): CatalogRepository
}
