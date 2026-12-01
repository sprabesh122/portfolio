package com.example.portfolio.feature.navigation

import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController

/**
 * Extension function to navigate to a top-level destination.
 * Handles back stack management to ensure proper navigation behavior.
 *
 * @param destination The destination to navigate to
 */
fun NavHostController.navigateToTopLevel(
    destination: Destination
) {
    if (
        currentDestination?.hasRoute(
            destination::class
        ) == true
    ) {
        return
    }

    navigate(destination) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }

        launchSingleTop = true
        restoreState = true
    }
}