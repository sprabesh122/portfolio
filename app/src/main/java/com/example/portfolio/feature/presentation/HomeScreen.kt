package com.example.portfolio.feature.presentation

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.portfolio.R
import com.example.portfolio.feature.data.dailyToolkit
import com.example.portfolio.feature.data.recognitionEntries
import com.example.portfolio.feature.models.Profile
import com.example.portfolio.feature.models.Recognition
import com.example.portfolio.feature.models.TopBar
import com.example.portfolio.ui.theme.DarkBackground
import com.example.portfolio.ui.theme.PortfolioScreenColors
import com.example.portfolio.ui.theme.PortfolioTheme
import com.example.portfolio.ui.theme.portfolioScreenColors

private val HomeInter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_bold, FontWeight.Bold)
)

private val HomeMono = FontFamily(
    Font(R.font.roboto_mono_regular, FontWeight.Normal),
    Font(R.font.roboto_mono_medium, FontWeight.Medium)
)

private val portfolioTechnologies = listOf(
    "Kotlin",
    "Jetpack Compose",
    "Navigation Compose",
    "Material 3"
)


/**
 * Home screen displaying profile overview, production metrics, recognitions, and navigation links.
 *
 * @param topBar Top bar information for the screen
 * @param profile User profile data (name and role)
 * @param recognitions List of professional recognitions/awards
 * @param isDarkTheme Whether the app is in dark theme mode
 * @param onThemeClick Callback when theme toggle button is clicked
 * @param onExploreWorkClick Callback to navigate to experience screen
 * @param onEducationClick Callback to navigate to education screen
 * @param onAboutClick Callback to navigate to about screen
 * @param onProjectsClick Callback to navigate to projects screen
 * @param modifier Modifier for the screen layout
 */
@Composable
fun HomeScreen(
    topBar: TopBar,
    profile: Profile,
    recognitions: List<Recognition>,
    isDarkTheme: Boolean,
    onThemeClick: () -> Unit,
    onExploreWorkClick: () -> Unit,
    onEducationClick: () -> Unit,
    onAboutClick: () -> Unit,
    onProjectsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = portfolioScreenColors(isDarkTheme)
    val listState = rememberLazyListState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        TopBarComposable(
            topBar = topBar,
            isDarkTheme = isDarkTheme,
            onThemeClick = onThemeClick
        )

        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(
                start = 20.dp,
                end = 20.dp,
                top = 16.dp,
                bottom = 48.dp
            ),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item(key = "profile") {
                HomeProfileCard(
                    profile = profile,
                    colors = colors,
                    onExploreWorkClick = onExploreWorkClick
                )
            }

            item(key = "production") {
                HomeProductionSection(
                    colors = colors
                )
            }

            item(key = "recognition") {
                HomeRecognitionSection(
                    recognitions = recognitions,
                    colors = colors
                )
            }

            item(key = "daily_toolkit") {
                DailyToolkitSection(
                    skills = dailyToolkit,
                    colors = colors,
                    onAboutClick = onAboutClick
                )
            }

            item(key = "featured_project") {
                FeaturedProjectSection(
                    colors = colors,
                    onProjectsClick = onProjectsClick
                )
            }

            item(key = "explore_journey") {
                ExploreJourneySection(
                    colors = colors,
                    onEducationClick = onEducationClick,
                    onExperienceClick = onExploreWorkClick,
                    onAboutClick = onAboutClick
                )
            }
        }
    }
}


@Composable
private fun HomeProfileCard(
    profile: Profile,
    colors: PortfolioScreenColors,
    onExploreWorkClick: () -> Unit
) {
    HomePanel(colors = colors) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HomeMonogram(
                colors = colors,
                modifier = Modifier.size(104.dp)
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                HomeKicker(
                    text = "HELLO, I’M PRABESH",
                    color = colors.green
                )

                HomeTag(
                    label = profile.role,
                    backgroundColor = colors.greenSurface,
                    contentColor = colors.green
                )

                HomeText(
                    text = "Kotlin / Jetpack Compose",
                    color = colors.secondaryText,
                    size = 12
                )
            }
        }

        HomeText(
            text = profile.name.replaceFirst(" ", "\n"),
            color = colors.primaryText,
            size = 42,
            lineHeight = 47.04,
            letterSpacing = -1.5
        )

        HomeText(
            text = "Thoughtful UI. Resilient systems.",
            color = colors.primaryText,
            size = 20
        )

        HomeText(
            text = "2+ years building scalable, production-grade Android apps. From API contracts to a stable release, I own the whole feature.",
            color = colors.secondaryText,
            size = 15
        )

        HomeTechnologyTags(
            technologies = listOf(
                "Lowe’s India",
                "Bengaluru"
            ),
            colors = colors
        )

        HomePrimaryAction(
            label = "Explore my work",
            colors = colors,
            onClick = onExploreWorkClick
        )
    }
}


@Composable
private fun HomeMonogram(
    colors: PortfolioScreenColors,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val shape = RoundedCornerShape(
        if (compact) 12.dp else 28.dp
    )

    Box(
        modifier = modifier
            .background(
                color = colors.greenSurface,
                shape = shape
            )
            .border(
                width = 1.dp,
                color = colors.green,
                shape = shape
            ),
        contentAlignment = Alignment.Center
    ) {
        HomeText(
            text = "PS",
            color = colors.green,
            size = if (compact) 17 else 44,
            letterSpacing = if (compact) -1.0 else -3.0,
            lineHeight = if (compact) 20.0 else 52.0
        )
    }
}


@Composable
private fun HomeProductionSection(
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HomeSectionHeading(
            title = "Made for production",
            subtitle = "IMPACT / LOWE’S",
            colors = colors
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HomeMetricCard(
                value = "2+",
                label = "Years in Android",
                iconRes = R.drawable.ic_code_xml,
                iconColor = colors.purple,
                colors = colors,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )

            HomeMetricCard(
                value = "10+",
                label = "Features delivered",
                iconRes = R.drawable.ic_zap,
                iconColor = colors.gold,
                colors = colors,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
        }

        ProductionQualityCard(
            colors = colors
        )

        HomeRevenueCard(
            title = "GIG PROMO LOYALTY",
            revenue = "\$52M",
            description = "Business impact across PLP and Cart through customer sign-in and loyalty onboarding. Owned Android delivery from technical spike and API contracts through stable rollout.",
            colors = colors
        )

        HomeRevenueCard(
            title = "PDP FULFILLMENT",
            revenue = "\$22M",
            description = "Business impact from surfacing available fulfillment methods directly on the Product Detail Page, improving visibility of delivery and pickup options.",
            colors = colors
        )

        HomePromotionCard(
            colors = colors
        )
    }
}


@Composable
private fun HomeMetricCard(
    value: String,
    label: String,
    @DrawableRes iconRes: Int,
    iconColor: Color,
    colors: PortfolioScreenColors,
    modifier: Modifier = Modifier
) {
    HomePanel(
        colors = colors,
        modifier = modifier,
        padding = 18,
        spacing = 8
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = iconColor
        )

        HomeText(
            text = value,
            color = colors.primaryText,
            size = 32,
            lineHeight = 36.0,
            fontWeight = FontWeight.Bold
        )

        HomeText(
            text = label,
            color = colors.secondaryText,
            size = 12
        )
    }
}


@Composable
private fun ProductionQualityCard(
    colors: PortfolioScreenColors
) {
    HomePanel(
        colors = colors,
        backgroundColor = colors.greenSurface
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(
                    R.drawable.ic_shield_check
                ),
                contentDescription = null,
                modifier = Modifier.size(28.dp),
                tint = colors.green
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                HomeText(
                    text = "0 post-release P0 issues",
                    color = colors.primaryText,
                    size = 18
                )

                HomeText(
                    text = "Across delivered production features.",
                    color = colors.secondaryText,
                    size = 12
                )
            }
        }
    }
}


@Composable
private fun HomeRevenueCard(
    title: String,
    revenue: String,
    description: String,
    colors: PortfolioScreenColors
) {
    HomePanel(colors = colors) {
        HomeKicker(
            text = title,
            color = colors.green
        )

        HomeText(
            text = revenue,
            color = colors.green,
            size = 38,
            lineHeight = 42.56,
            letterSpacing = -1.0
        )

        HomeText(
            text = description,
            color = colors.secondaryText,
            size = 14
        )
    }
}


@Composable
private fun HomePromotionCard(
    colors: PortfolioScreenColors
) {
    HomePanel(
        colors = colors,
        backgroundColor = colors.purpleSurface
    ) {
        HomeKicker(
            text = "MILESTONE / AUG 2026",
            color = colors.purple
        )

        HomeText(
            text = "Associate Software Engineer → Software Engineer at Lowe’s India",
            color = colors.primaryText,
            size = 14
        )
    }
}


@Composable
private fun HomeRecognitionSection(
    recognitions: List<Recognition>,
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HomeSectionHeading(
            title = "Recognition",
            subtitle = "THE WORK, RECOGNIZED",
            colors = colors
        )

        recognitions.forEach { recognition ->
            HomeRecognitionCard(
                recognition = recognition,
                colors = colors
            )
        }
    }
}

@Composable
private fun HomeRecognitionCard(
    recognition: Recognition,
    colors: PortfolioScreenColors
) {
    val isWebby = recognition.title == "Webby Award"

    val backgroundColor = when (recognition.title) {
        "Webby Award" -> colors.goldSurface
        "Raise the Roof" -> colors.greenSurface
        else -> colors.purpleSurface
    }

    val displayTitle = if (isWebby) {
        "${recognition.title} ${recognition.year}"
    } else {
        "${recognition.title} · ${recognition.year}"
    }

    HomePanel(
        colors = colors,
        backgroundColor = backgroundColor
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(
                    R.drawable.ic_trophy
                ),
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = if (isWebby) {
                    colors.gold
                } else {
                    colors.green
                }
            )

            HomeText(
                text = displayTitle,
                color = colors.primaryText,
                size = 16,
                modifier = Modifier.weight(1f)
            )
        }

        HomeText(
            text = recognition.description,
            color = colors.secondaryText,
            size = 12
        )
    }
}


@Composable
private fun DailyToolkitSection(
    skills: List<String>,
    colors: PortfolioScreenColors,
    onAboutClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HomeSectionHeading(
            title = "Daily toolkit",
            subtitle = "ANDROID / CORE",
            colors = colors
        )

        HomeTechnologyTags(
            technologies = skills,
            colors = colors
        )

        HomeSectionLink(
            title = "The full engineering toolkit",
            description = "Architecture, data & delivery · About",
            iconRes = R.drawable.ic_code_xml,
            colors = colors,
            onClick = onAboutClick
        )
    }
}


@Composable
private fun FeaturedProjectSection(
    colors: PortfolioScreenColors,
    onProjectsClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HomeSectionHeading(
            title = "Featured project",
            subtitle = "PERSONAL / 01",
            colors = colors
        )

        HomePortfolioProjectCard(
            colors = colors,
            onClick = onProjectsClick
        )
    }
}

@Composable
internal fun HomePortfolioProjectCard(
    colors: PortfolioScreenColors,
    onClick: () -> Unit,
    showAction: Boolean = true,
    modifier: Modifier = Modifier
) {
    HomePanel(
        colors = colors,
        modifier = modifier
    ) {
        HomeText(
            text = "Portfolio.",
            color = colors.primaryText,
            size = 28,
            lineHeight = 34.0,
            fontWeight = FontWeight.Bold
        )

        HomeText(
            text = "A native Android portfolio built with Kotlin and Jetpack Compose, featuring type-safe navigation, adaptive themes and reusable UI components.",
            color = colors.secondaryText,
            size = 14
        )

        PortfolioConceptPreview(
            colors = colors
        )

        HomeTechnologyTags(
            technologies = portfolioTechnologies,
            colors = colors
        )

        if (showAction) {
            HomePrimaryAction(
                label = "View portfolio project",
                colors = colors,
                onClick = onClick
            )
        }
    }
}


@Composable
private fun PortfolioConceptPreview(
    colors: PortfolioScreenColors
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = colors.neutralChip,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(
            width = 1.dp,
            color = colors.border
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HomeMonogram(
                    colors = colors,
                    modifier = Modifier.size(40.dp),
                    compact = true
                )

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    HomeText(
                        text = "Portfolio",
                        color = colors.primaryText,
                        size = 14
                    )

                    HomeText(
                        text = "PRABESH / ANDROID",
                        color = colors.secondaryText,
                        size = 9,
                        fontFamily = HomeMono,
                        lineHeight = 12.0
                    )
                }

                HomeTag(
                    label = "Native UI",
                    backgroundColor = colors.greenSurface,
                    contentColor = colors.green
                )
            }

            HomeText(
                text = "Thoughtful UI.\nResilient systems.",
                color = colors.primaryText,
                size = 24,
                lineHeight = 28.0,
                letterSpacing = -0.5
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PortfolioMetricCard(
                    value = "5",
                    label = "Main destinations",
                    backgroundColor = colors.surface,
                    colors = colors,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )

                PortfolioMetricCard(
                    value = "2",
                    label = "Visual themes",
                    backgroundColor = colors.greenSurface,
                    colors = colors,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )
            }

            HomeText(
                text = "NATIVE ANDROID · JETPACK COMPOSE",
                color = colors.secondaryText,
                size = 10,
                fontFamily = HomeMono
            )
        }
    }
}

@Composable
private fun PortfolioMetricCard(
    value: String,
    label: String,
    backgroundColor: Color,
    colors: PortfolioScreenColors,
    modifier: Modifier = Modifier
) {
    HomePanel(
        colors = colors,
        modifier = modifier,
        backgroundColor = backgroundColor,
        padding = 12,
        spacing = 4
    ) {
        HomeText(
            text = value,
            color = colors.green,
            size = 28,
            lineHeight = 32.0
        )

        HomeText(
            text = label,
            color = colors.secondaryText,
            size = 11
        )
    }
}


@Composable
private fun ExploreJourneySection(
    colors: PortfolioScreenColors,
    onEducationClick: () -> Unit,
    onExperienceClick: () -> Unit,
    onAboutClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        HomeSectionHeading(
            title = "Explore the journey",
            colors = colors
        )

        HomeSectionLink(
            title = "Education",
            description = "NIT Rourkela · 8.53/10 CGPA",
            iconRes = R.drawable.ic_graduation_cap,
            colors = colors,
            onClick = onEducationClick
        )

        HomeSectionLink(
            title = "Experience",
            description = "Lowe’s India & Digit Insurance",
            iconRes = R.drawable.ic_briefcase_business,
            colors = colors,
            onClick = onExperienceClick
        )

        HomeSectionLink(
            title = "About & contact",
            description = "Approach, skills and ways to connect",
            iconRes = R.drawable.ic_user_round,
            colors = colors,
            onClick = onAboutClick
        )
    }
}


@Composable
private fun HomeSectionLink(
    title: String,
    description: String,
    @DrawableRes iconRes: Int,
    colors: PortfolioScreenColors,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 75.dp)
                .clickable(
                    role = Role.Button,
                    onClick = onClick
                )
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = colors.greenSurface,
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(iconRes),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = colors.green
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                HomeText(
                    text = title,
                    color = colors.primaryText,
                    size = 14
                )

                HomeText(
                    text = description,
                    color = colors.secondaryText,
                    size = 12
                )
            }

            Icon(
                painter = painterResource(
                    R.drawable.ic_education_arrow_up_right
                ),
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = colors.secondaryText
            )
        }

        HorizontalDivider(
            thickness = 1.dp,
            color = colors.border
        )
    }
}


@Composable
private fun HomePanel(
    colors: PortfolioScreenColors,
    modifier: Modifier = Modifier,
    backgroundColor: Color = colors.surface,
    padding: Int = 20,
    spacing: Int = 14,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = backgroundColor,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(
            width = 1.dp,
            color = colors.border
        )
    ) {
        Column(
            modifier = Modifier.padding(padding.dp),
            verticalArrangement = Arrangement.spacedBy(
                spacing.dp
            ),
            content = content
        )
    }
}


@Composable
private fun HomeSectionHeading(
    title: String,
    colors: PortfolioScreenColors,
    subtitle: String = ""
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        HomeText(
            text = title,
            color = colors.primaryText,
            size = 20,
            lineHeight = 24.0,
            letterSpacing = -0.5,
            modifier = Modifier
                .weight(1f)
                .alignByBaseline()
        )

        if (subtitle.isNotBlank()) {
            HomeText(
                text = subtitle,
                color = colors.secondaryText,
                size = 9,
                lineHeight = 11.0,
                fontFamily = HomeMono,
                modifier = Modifier.alignByBaseline()
            )
        }
    }
}


@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HomeTechnologyTags(
    technologies: List<String>,
    colors: PortfolioScreenColors
) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        technologies.forEach { technology ->
            HomeTag(
                label = technology,
                backgroundColor = colors.neutralChip,
                contentColor = colors.secondaryText
            )
        }
    }
}

@Composable
private fun HomeTag(
    label: String,
    backgroundColor: Color,
    contentColor: Color
) {
    Box(
        modifier = Modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(100.dp)
            )
            .padding(
                horizontal = 10.dp,
                vertical = 6.dp
            ),
        contentAlignment = Alignment.Center
    ) {
        HomeText(
            text = label,
            color = contentColor,
            size = 11,
            lineHeight = 13.0
        )
    }
}


@Composable
private fun HomePrimaryAction(
    label: String,
    colors: PortfolioScreenColors,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(14.dp)

    val contentColor = if (colors.background == DarkBackground) {
        DarkBackground
    } else {
        Color.White
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .clip(shape)
            .background(colors.green)
            .clickable(
                role = Role.Button,
                onClick = onClick
            )
            .padding(
                horizontal = 16.dp,
                vertical = 12.dp
            ),
        horizontalArrangement = Arrangement.spacedBy(
            space = 10.dp,
            alignment = Alignment.CenterHorizontally
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HomeText(
            text = label,
            color = contentColor,
            size = 14,
            lineHeight = 18.0
        )

        Icon(
            painter = painterResource(
                R.drawable.ic_home_arrow_right
            ),
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = contentColor
        )
    }
}


@Composable
private fun HomeKicker(
    text: String,
    color: Color
) {
    HomeText(
        text = text,
        color = color,
        size = 10,
        lineHeight = 15.0,
        letterSpacing = 1.1,
        fontFamily = HomeMono,
        fontWeight = FontWeight.Medium
    )
}

@Composable
private fun HomeText(
    text: String,
    color: Color,
    size: Int,
    modifier: Modifier = Modifier,
    lineHeight: Double = size * 1.55,
    letterSpacing: Double = 0.0,
    fontFamily: FontFamily = HomeInter,
    fontWeight: FontWeight = FontWeight.Normal
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        style = TextStyle(
            fontFamily = fontFamily,
            fontWeight = fontWeight,
            fontSize = size.sp,
            lineHeight = lineHeight.sp,
            letterSpacing = letterSpacing.sp,
            platformStyle = PlatformTextStyle(
                includeFontPadding = false
            )
        )
    )
}


private val previewProfile = Profile(
    name = "Prabesh Kumar Sah",
    role = "Android Developer"
)


@Preview(
    name = "Home - Light",
    widthDp = 412,
    heightDp = 900,
    showBackground = true
)
@Composable
private fun HomeLightPreview() {
    HomeScreenPreview(
        isDarkTheme = false
    )
}

@Preview(
    name = "Home - Dark",
    widthDp = 412,
    heightDp = 900,
    showBackground = true
)
@Composable
private fun HomeDarkPreview() {
    HomeScreenPreview(
        isDarkTheme = true
    )
}

@Composable
private fun HomeScreenPreview(
    isDarkTheme: Boolean
) {
    PortfolioTheme(darkTheme = isDarkTheme) {
        HomeScreen(
            topBar = TopBar(pageName = "Portfolio"),
            profile = previewProfile,
            recognitions = recognitionEntries,
            isDarkTheme = isDarkTheme,
            onThemeClick = {},
            onExploreWorkClick = {},
            onEducationClick = {},
            onAboutClick = {},
            onProjectsClick = {}
        )
    }
}


@Preview(
    name = "Profile Card",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun HomeProfilePreview() {
    PortfolioTheme(darkTheme = false) {
        Box(
            modifier = Modifier
                .background(
                    portfolioScreenColors(false).background
                )
                .padding(20.dp)
        ) {
            HomeProfileCard(
                profile = previewProfile,
                colors = portfolioScreenColors(false),
                onExploreWorkClick = {}
            )
        }
    }
}


@Preview(
    name = "Made for Production",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun HomeProductionPreview() {
    PortfolioTheme(darkTheme = false) {
        Box(
            modifier = Modifier
                .background(
                    portfolioScreenColors(false).background
                )
                .padding(20.dp)
        ) {
            HomeProductionSection(
                colors = portfolioScreenColors(false)
            )
        }
    }
}


@Preview(
    name = "Recognition",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun HomeRecognitionPreview() {
    PortfolioTheme(darkTheme = true) {
        Box(
            modifier = Modifier
                .background(
                    portfolioScreenColors(true).background
                )
                .padding(20.dp)
        ) {
            HomeRecognitionSection(
                recognitions = recognitionEntries,
                colors = portfolioScreenColors(true)
            )
        }
    }
}


@Preview(
    name = "Daily Toolkit",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun HomeToolkitPreview() {
    PortfolioTheme(darkTheme = false) {
        Box(
            modifier = Modifier
                .background(
                    portfolioScreenColors(false).background
                )
                .padding(20.dp)
        ) {
            DailyToolkitSection(
                skills = dailyToolkit,
                colors = portfolioScreenColors(false),
                onAboutClick = {}
            )
        }
    }
}


@Preview(
    name = "Featured Project - Light",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun FeaturedProjectLightPreview() {
    FeaturedProjectPreview(
        isDarkTheme = false
    )
}

@Preview(
    name = "Featured Project - Dark",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun FeaturedProjectDarkPreview() {
    FeaturedProjectPreview(
        isDarkTheme = true
    )
}

@Composable
private fun FeaturedProjectPreview(
    isDarkTheme: Boolean
) {
    val colors = portfolioScreenColors(isDarkTheme)

    PortfolioTheme(darkTheme = isDarkTheme) {
        Box(
            modifier = Modifier
                .background(colors.background)
                .padding(20.dp)
        ) {
            FeaturedProjectSection(
                colors = colors,
                onProjectsClick = {}
            )
        }
    }
}


@Preview(
    name = "Explore Journey",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun HomeJourneyPreview() {
    PortfolioTheme(darkTheme = true) {
        Box(
            modifier = Modifier
                .background(
                    portfolioScreenColors(true).background
                )
                .padding(20.dp)
        ) {
            ExploreJourneySection(
                colors = portfolioScreenColors(true),
                onEducationClick = {},
                onExperienceClick = {},
                onAboutClick = {}
            )
        }
    }
}