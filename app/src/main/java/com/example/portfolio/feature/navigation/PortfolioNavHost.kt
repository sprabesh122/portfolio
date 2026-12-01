package com.example.portfolio.feature.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.portfolio.feature.data.aboutProfile
import com.example.portfolio.feature.data.contactLinks
import com.example.portfolio.feature.data.currentExperience
import com.example.portfolio.feature.data.earlierExperience
import com.example.portfolio.feature.data.educationEntries
import com.example.portfolio.feature.data.journeyMilestones
import com.example.portfolio.feature.data.recognitionEntries
import com.example.portfolio.feature.data.skillCategories
import com.example.portfolio.feature.data.workHighlights
import com.example.portfolio.feature.data.workPrinciples
import com.example.portfolio.feature.models.Profile
import com.example.portfolio.feature.models.TopBar
import com.example.portfolio.feature.presentation.AboutScreen
import com.example.portfolio.feature.presentation.EducationScreen
import com.example.portfolio.feature.presentation.ExperienceScreen
import com.example.portfolio.feature.presentation.HomeScreen
import com.example.portfolio.feature.presentation.ProjectsScreen
import com.example.portfolio.ui.theme.PortfolioThemeMode

/**
 * Navigation host for the Portfolio application.
 * Sets up the navigation graph with all destinations and their corresponding screens.
 *
 * @param navController The navigation controller for managing navigation
 * @param isDarkTheme Whether the app is in dark theme mode
 * @param themeMode The current theme mode
 * @param onThemeModeChange Callback when theme mode changes
 * @param onThemeClick Callback when theme toggle button is clicked
 * @param modifier Modifier for the nav host
 */
@Composable
fun PortfolioNavHost(
    navController: NavHostController,
    isDarkTheme: Boolean,
    themeMode: PortfolioThemeMode,
    onThemeModeChange: (PortfolioThemeMode) -> Unit,
    onThemeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Destination.Home,
        modifier = modifier
    ) {
        composable<Destination.Home> {
            HomeScreen(
                topBar = TopBar(
                    pageName = "Portfolio"
                ),
                profile = Profile(
                    name = "Prabesh Kumar Sah",
                    role = "Android Developer"
                ),
                recognitions = recognitionEntries,
                isDarkTheme = isDarkTheme,
                onThemeClick = onThemeClick,
                onExploreWorkClick = {
                    navController.navigateToTopLevel(
                        Destination.Experience
                    )
                },
                onEducationClick = {
                    navController.navigateToTopLevel(
                        Destination.Education
                    )
                },
                onAboutClick = {
                    navController.navigateToTopLevel(
                        Destination.About
                    )
                },
                onProjectsClick = {
                    navController.navigateToTopLevel(
                        Destination.Projects
                    )
                }
            )
        }

        composable<Destination.Education> {
            EducationScreen(
                educations = educationEntries,
                milestones = journeyMilestones,
                isDarkTheme = isDarkTheme,
                onThemeClick = onThemeClick,
                onExperienceClick = {
                    navController.navigateToTopLevel(
                        Destination.Experience
                    )
                }
            )
        }

        composable<Destination.About> {
            val context = LocalContext.current

            AboutScreen(
                profile = aboutProfile,
                principles = workPrinciples,
                categories = skillCategories,
                contacts = contactLinks,
                themeMode = themeMode,
                isDarkTheme = isDarkTheme,
                onThemeClick = onThemeClick,
                onThemeModeChange = onThemeModeChange,
                onContactClick = { contact ->
                    openContact(
                        context = context,
                        contact = contact
                    )
                }
            )
        }

        composable<Destination.Projects> {
            ProjectsScreen(
                isDarkTheme = isDarkTheme,
                onThemeClick = onThemeClick
            )
        }

        composable<Destination.Experience> {
            ExperienceScreen(
                currentRole = currentExperience,
                earlierRole = earlierExperience,
                highlights = workHighlights,
                recognitions = recognitionEntries,
                isDarkTheme = isDarkTheme,
                onThemeClick = onThemeClick
            )
        }
    }
}