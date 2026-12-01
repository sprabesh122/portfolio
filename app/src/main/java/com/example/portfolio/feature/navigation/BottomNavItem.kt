package com.example.portfolio.feature.navigation

import androidx.annotation.DrawableRes

/**
 * Represents an item in the bottom navigation bar.
 * Contains destination, label, and icon resource.
 */
data class BottomNavItem(
    val destination: Destination,
    val label: String,
    @DrawableRes val iconRes: Int
)