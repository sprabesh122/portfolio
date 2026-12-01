package com.example.portfolio

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.portfolio.feature.navigation.BottomNavigationBar
import com.example.portfolio.feature.navigation.Destination
import com.example.portfolio.feature.navigation.PortfolioNavHost
import com.example.portfolio.feature.navigation.bottomNavItems
import com.example.portfolio.feature.navigation.navigateToTopLevel
import com.example.portfolio.ui.theme.PortfolioThemeMode
import com.example.portfolio.ui.theme.portfolioScreenColors

/**
 * Root composable for the Portfolio application.
 *
 * Sets up the navigation host, bottom navigation bar, and screen-specific background colors.
 * Manages navigation state and coordinates theme-related callbacks across all screens.
 *
 * @param isDarkTheme Whether the app is currently in dark theme mode
 * @param themeMode The selected theme mode (LIGHT, DARK, or SYSTEM)
 * @param onThemeModeChange Callback when user explicitly changes theme mode
 * @param onThemeClick Callback when theme toggle button is clicked
 * @param modifier Modifier for the root layout
 */
@Composable
fun PortfolioApp(
    isDarkTheme: Boolean,
    themeMode: PortfolioThemeMode,
    onThemeModeChange: (PortfolioThemeMode) -> Unit,
    onThemeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val currentDestination = backStackEntry?.destination

    val selectedDestination = bottomNavItems.firstOrNull { item ->
        currentDestination?.hasRoute(
            item.destination::class
        ) == true
    }?.destination

    val screenBackground =
        portfolioScreenColors(isDarkTheme).background

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = screenBackground,
        bottomBar = {
            BottomNavigationBar(
                items = bottomNavItems,
                selectedDestination = selectedDestination,
                isDarkTheme = isDarkTheme,
                backgroundColor = screenBackground,
                onItemClick = { destination ->
                    navController.navigateToTopLevel(destination)
                }
            )
        }
    ) { innerPadding ->
        PortfolioNavHost(
            navController = navController,
            isDarkTheme = isDarkTheme,
            themeMode = themeMode,
            onThemeModeChange = onThemeModeChange,
            onThemeClick = onThemeClick,
            modifier = Modifier.padding(innerPadding)
        )
    }
}