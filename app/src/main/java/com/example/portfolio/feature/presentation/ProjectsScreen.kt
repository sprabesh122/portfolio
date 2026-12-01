package com.example.portfolio.feature.presentation

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.portfolio.R
import com.example.portfolio.feature.models.TopBar
import com.example.portfolio.ui.theme.PortfolioScreenColors
import com.example.portfolio.ui.theme.PortfolioTheme
import com.example.portfolio.ui.theme.portfolioScreenColors

private val ProjectsInter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_bold, FontWeight.Bold)
)

private val ProjectsMono = FontFamily(
    Font(R.font.roboto_mono_regular, FontWeight.Normal),
    Font(R.font.roboto_mono_medium, FontWeight.Medium)
)


/**
 * Projects screen displaying the portfolio project and engineering highlights.
 *
 * @param isDarkTheme Whether the app is in dark theme mode
 * @param onThemeClick Callback when theme toggle button is clicked
 * @param modifier Modifier for the screen layout
 */
@Composable
fun ProjectsScreen(
    isDarkTheme: Boolean,
    onThemeClick: () -> Unit,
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
            topBar = TopBar(pageName = "Projects"),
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
            item(key = "introduction") {
                ProjectsIntroduction(
                    colors = colors
                )
            }

            item(key = "portfolio_project") {
                HomePortfolioProjectCard(
                    colors = colors,
                    showAction = false,
                    onClick = {}
                )
            }

            item(key = "engineering_highlights") {
                EngineeringHighlightsSection(
                    colors = colors
                )
            }
        }
    }
}


@Composable
private fun ProjectsIntroduction(
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ProjectsText(
            text = "03 / PERSONAL PROJECT",
            color = colors.green,
            size = 10,
            lineHeight = 15.0,
            letterSpacing = 1.1,
            fontFamily = ProjectsMono,
            fontWeight = FontWeight.Medium
        )

        ProjectsText(
            text = "Designed with care.\nBuilt with purpose.",
            color = colors.primaryText,
            size = 38,
            lineHeight = 42.56,
            letterSpacing = -1.0
        )

        ProjectsText(
            text = "A native Android experience bringing together thoughtful design, modern navigation and adaptive themes.",
            color = colors.secondaryText,
            size = 14
        )
    }
}


@Composable
private fun EngineeringHighlightsSection(
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        ProjectsSectionHeading(
            title = "Engineering highlights",
            subtitle = "UNDER THE HOOD",
            colors = colors
        )

        EngineeringHighlightRow(
            title = "Type-safe navigation",
            description = "Serializable destinations, centralized navigation, back stack management and automatic destination selection using Navigation Compose.",
            iconRes = R.drawable.ic_code_xml,
            colors = colors
        )

        EngineeringHighlightRow(
            title = "Adaptive appearance",
            description = "Light, Dark and System theme preferences with application-wide state hoisting and consistent design tokens.",
            iconRes = R.drawable.ic_zap,
            colors = colors
        )

        EngineeringHighlightRow(
            title = "Reusable UI components",
            description = "Declarative Compose layouts, slot-based APIs, reusable cards and responsive components designed around a consistent visual system.",
            iconRes = R.drawable.ic_layers,
            colors = colors
        )

        EngineeringHighlightRow(
            title = "Native Android integration",
            description = "Implicit intents for email, phone and LinkedIn, with graceful handling when a compatible application is unavailable.",
            iconRes = R.drawable.ic_education_arrow_up_right,
            colors = colors
        )

        EngineeringHighlightRow(
            title = "Predictable state and events",
            description = "Unidirectional data flow, stateless UI components and a single source of truth for navigation and appearance.",
            iconRes = R.drawable.ic_shield_check,
            colors = colors
        )
    }
}


@Composable
private fun EngineeringHighlightRow(
    title: String,
    description: String,
    @DrawableRes iconRes: Int,
    colors: PortfolioScreenColors
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            modifier = Modifier
                .padding(top = 3.dp)
                .size(20.dp),
            tint = colors.green
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            ProjectsText(
                text = title,
                color = colors.primaryText,
                size = 17
            )

            ProjectsText(
                text = description,
                color = colors.secondaryText,
                size = 14
            )
        }
    }
}


@Composable
private fun ProjectsSectionHeading(
    title: String,
    subtitle: String,
    colors: PortfolioScreenColors
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ProjectsText(
            text = title,
            color = colors.primaryText,
            size = 20,
            lineHeight = 24.0,
            letterSpacing = -0.5,
            modifier = Modifier
                .weight(1f)
                .alignByBaseline()
        )

        ProjectsText(
            text = subtitle,
            color = colors.secondaryText,
            size = 9,
            lineHeight = 11.0,
            fontFamily = ProjectsMono,
            modifier = Modifier.alignByBaseline()
        )
    }
}


@Composable
private fun ProjectsText(
    text: String,
    color: Color,
    size: Int,
    modifier: Modifier = Modifier,
    lineHeight: Double = size * 1.55,
    letterSpacing: Double = 0.0,
    fontFamily: FontFamily = ProjectsInter,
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


@Preview(
    name = "Projects - Light",
    widthDp = 412,
    heightDp = 900,
    showBackground = true
)
@Composable
private fun ProjectsLightPreview() {
    PortfolioTheme(darkTheme = false) {
        ProjectsScreen(
            isDarkTheme = false,
            onThemeClick = {}
        )
    }
}

@Preview(
    name = "Projects - Dark",
    widthDp = 412,
    heightDp = 900,
    showBackground = true
)
@Composable
private fun ProjectsDarkPreview() {
    PortfolioTheme(darkTheme = true) {
        ProjectsScreen(
            isDarkTheme = true,
            onThemeClick = {}
        )
    }
}


@Preview(
    name = "Engineering Highlights",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun EngineeringHighlightsPreview() {
    val colors = portfolioScreenColors(false)

    PortfolioTheme(darkTheme = false) {
        Box(
            modifier = Modifier
                .background(colors.background)
                .padding(20.dp)
        ) {
            EngineeringHighlightsSection(
                colors = colors
            )
        }
    }
}