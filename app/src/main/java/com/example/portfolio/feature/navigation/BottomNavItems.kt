package com.example.portfolio.feature.navigation

import com.example.portfolio.R

/**
 * List of bottom navigation items.
 * Defines the navigation destinations for the app.
 */
val bottomNavItems = listOf(
    BottomNavItem(
        destination = Destination.Home,
        label = "Home",
        iconRes = R.drawable.ic_house
    ),
    BottomNavItem(
        destination = Destination.Education,
        label = "Education",
        iconRes = R.drawable.ic_graduation_cap
    ),
    BottomNavItem(
        destination = Destination.Experience,
        label = "Experience",
        iconRes = R.drawable.ic_briefcase_business
    ),
    BottomNavItem(
        destination = Destination.Projects,
        label = "Projects",
        iconRes = R.drawable.ic_layers
    ),
    BottomNavItem(
        destination = Destination.About,
        label = "About",
        iconRes = R.drawable.ic_user_round
    )
)