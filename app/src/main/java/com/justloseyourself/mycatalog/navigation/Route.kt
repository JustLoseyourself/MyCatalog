package com.justloseyourself.mycatalog.navigation

import kotlinx.serialization.Serializable

sealed interface Route {

    @Serializable
    data object Catalog : Route

    @Serializable
    data class Detail(val bookId: String) : Route
}
