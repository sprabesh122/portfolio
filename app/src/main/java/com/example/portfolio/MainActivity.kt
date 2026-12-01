package com.example.portfolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.core.view.WindowCompat
import com.example.portfolio.ui.theme.PortfolioTheme
import com.example.portfolio.ui.theme.PortfolioThemeMode

/**
 * Main entry point for the Portfolio application.
 *
 * Handles theme persistence, edge-to-edge display, and sets up the Compose UI hierarchy.
 * Theme preferences are persisted using SharedPreferences and restored on app launch.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val preferences = getSharedPreferences(
            PREFERENCES_NAME,
            MODE_PRIVATE
        )

        val savedThemeMode = preferences.getString(
            KEY_THEME_MODE,
            PortfolioThemeMode.LIGHT.name
        )

        val initialThemeMode =
            PortfolioThemeMode.entries.firstOrNull {
                it.name == savedThemeMode
            } ?: PortfolioThemeMode.LIGHT

        setContent {
            var themeMode by remember {
                mutableStateOf(initialThemeMode)
            }

            val isDarkTheme = when (themeMode) {
                PortfolioThemeMode.SYSTEM ->
                    isSystemInDarkTheme()

                PortfolioThemeMode.LIGHT ->
                    false

                PortfolioThemeMode.DARK ->
                    true
            }

            val updateThemeMode: (PortfolioThemeMode) -> Unit =
                { newMode ->
                    if (themeMode != newMode) {
                        themeMode = newMode

                        preferences.edit()
                            .putString(
                                KEY_THEME_MODE,
                                newMode.name
                            )
                            .apply()
                    }
                }

            SideEffect {
                WindowCompat.getInsetsController(
                    window,
                    window.decorView
                ).apply {
                    isAppearanceLightStatusBars = !isDarkTheme
                    isAppearanceLightNavigationBars = !isDarkTheme
                }
            }

            PortfolioTheme(
                darkTheme = isDarkTheme
            ) {
                PortfolioApp(
                    isDarkTheme = isDarkTheme,
                    themeMode = themeMode,
                    onThemeModeChange = updateThemeMode,
                    onThemeClick = {
                        updateThemeMode(
                            if (isDarkTheme) {
                                PortfolioThemeMode.LIGHT
                            } else {
                                PortfolioThemeMode.DARK
                            }
                        )
                    }
                )
            }
        }
    }

    private companion object {
        const val PREFERENCES_NAME = "portfolio_preferences"
        const val KEY_THEME_MODE = "theme_mode"
    }
}