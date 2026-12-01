package com.example.portfolio.feature.navigation

import kotlinx.serialization.Serializable

/**
 * Sealed interface defining all navigation destinations in the app.
 * Each destination is marked as @Serializable for type-safe navigation.
 */
sealed interface Destination {

    @Serializable
    data object Home : Destination

    @Serializable
    data object Education : Destination

    @Serializable
    data object Experience : Destination

    @Serializable
    data object Projects : Destination

    @Serializable
    data object About : Destination
}