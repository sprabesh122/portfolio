package com.example.portfolio.feature.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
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
import com.example.portfolio.feature.data.currentExperience
import com.example.portfolio.feature.data.earlierExperience
import com.example.portfolio.feature.data.recognitionEntries
import com.example.portfolio.feature.data.workHighlights
import com.example.portfolio.feature.models.HighlightType
import com.example.portfolio.feature.models.Recognition
import com.example.portfolio.feature.models.TopBar
import com.example.portfolio.feature.models.WorkExperience
import com.example.portfolio.feature.models.WorkHighlight
import com.example.portfolio.ui.theme.PortfolioScreenColors
import com.example.portfolio.ui.theme.PortfolioTheme
import com.example.portfolio.ui.theme.portfolioScreenColors

private val ExperienceInter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_bold, FontWeight.Bold)
)

private val ExperienceMono = FontFamily(
    Font(R.font.roboto_mono_regular, FontWeight.Normal),
    Font(R.font.roboto_mono_medium, FontWeight.Medium)
)


/**
 * Experience screen displaying current and past work experience, business impact, production highlights, and recognitions.
 *
 * @param currentRole Current work experience details
 * @param earlierRole Earlier work experience details
 * @param highlights List of work highlights categorized by type (delivery, reliability, collaboration, quality)
 * @param recognitions List of professional recognitions/awards
 * @param isDarkTheme Whether the app is in dark theme mode
 * @param onThemeClick Callback when theme toggle button is clicked
 * @param modifier Modifier for the screen layout
 */
@Composable
fun ExperienceScreen(
    currentRole: WorkExperience,
    earlierRole: WorkExperience,
    highlights: List<WorkHighlight>,
    recognitions: List<Recognition>,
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
            topBar = TopBar(pageName = "Experience"),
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
                ExperienceIntroduction(
                    colors = colors
                )
            }

            item(key = "current_role") {
                CurrentExperienceCard(
                    experience = currentRole,
                    colors = colors
                )
            }

            item(key = "business_impact") {
                BusinessImpactSection(
                    colors = colors
                )
            }

            item(key = "production_heading") {
                ExperienceSectionHeading(
                    title = "The production work",
                    subtitle = "LOWE’S INDIA",
                    colors = colors
                )
            }

            items(
                items = highlights,
                key = { it.type.name }
            ) { highlight ->
                ProductionHighlight(
                    highlight = highlight,
                    colors = colors
                )
            }

            item(key = "earlier_experience") {
                EarlierExperienceSection(
                    experience = earlierRole,
                    colors = colors
                )
            }

            item(key = "recognition") {
                ExperienceRecognitionSection(
                    recognitions = recognitions,
                    colors = colors
                )
            }
        }
    }
}


@Composable
private fun ExperienceIntroduction(
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ExperienceKicker(
            text = "02 / OWNERSHIP & IMPACT",
            color = colors.green
        )

        ExperienceText(
            text = "Built to ship.\nBuilt to last.",
            color = colors.primaryText,
            size = 38,
            lineHeight = 42.56,
            letterSpacing = -1.0
        )

        ExperienceText(
            text = "End-to-end Android delivery. Business-critical releases. Reliability beyond the release day.",
            color = colors.secondaryText,
            size = 14
        )
    }
}


@Composable
private fun CurrentExperienceCard(
    experience: WorkExperience,
    colors: PortfolioScreenColors
) {
    ExperiencePanel(
        colors = colors
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ExperienceText(
                text = experience.company,
                color = colors.primaryText,
                size = 26,
                modifier = Modifier.weight(1f)
            )

            ExperienceTag(
                label = "Current",
                backgroundColor = colors.greenSurface,
                contentColor = colors.green
            )
        }

        ExperienceText(
            text = experience.role,
            color = colors.primaryText,
            size = 23
        )

        ExperienceKicker(
            text = experience.duration,
            color = colors.secondaryText
        )

        ExperienceText(
            text = experience.location,
            color = colors.secondaryText,
            size = 14
        )

        PromotionMilestone(
            colors = colors
        )

        TechnologyTags(
            technologies = experience.technologies,
            colors = colors
        )
    }
}


@Composable
private fun PromotionMilestone(
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = colors.purpleSurface,
                shape = RoundedCornerShape(14.dp)
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ExperienceKicker(
            text = "PROMOTED / AUG 2026",
            color = colors.purple
        )

        ExperienceText(
            text = "Associate Software Engineer → Software Engineer",
            color = colors.primaryText,
            size = 14
        )
    }
}


@Composable
private fun BusinessImpactSection(
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ExperienceSectionHeading(
            title = "Business impact",
            subtitle = "FEATURE OWNERSHIP",
            colors = colors
        )

        RevenueImpactCard(
            featureName = "GIG PROMO LOYALTY",
            revenue = "\$52M",
            headline = "Customer sign-in and loyalty onboarding",
            description = "Contributed to a business initiative across Product Listing Pages and Cart focused on customer sign-in and loyalty onboarding. Owned end-to-end Android delivery, from the technical spike and API contract definition through implementation and stable production rollout.",
            deliverySummary = "SPIKE → CONTRACT → BUILD → ROLLOUT",
            technologies = listOf(
                "PLP",
                "Cart",
                "Loyalty"
            ),
            colors = colors
        )

        RevenueImpactCard(
            featureName = "PDP FULFILLMENT",
            revenue = "\$22M",
            headline = "Fulfillment options upfront",
            description = "Implemented an improved Product Detail Page experience that surfaces available fulfillment methods upfront, enabling customers to discover delivery and pickup options without an additional interaction.",
            deliverySummary = "DISCOVER → SELECT → FULFILL",
            technologies = listOf(
                "PDP",
                "Fulfillment",
                "Customer experience"
            ),
            colors = colors
        )
    }
}


@Composable
private fun RevenueImpactCard(
    featureName: String,
    revenue: String,
    headline: String,
    description: String,
    deliverySummary: String,
    technologies: List<String>,
    colors: PortfolioScreenColors
) {
    ExperiencePanel(
        colors = colors,
        backgroundColor = colors.greenSurface
    ) {
        ExperienceKicker(
            text = featureName,
            color = colors.green
        )

        ExperienceText(
            text = revenue,
            color = colors.green,
            size = 48,
            lineHeight = 53.76,
            letterSpacing = -1.0
        )

        ExperienceText(
            text = "Reported business impact",
            color = colors.secondaryText,
            size = 12,
            lineHeight = 18.0
        )

        ExperienceText(
            text = headline,
            color = colors.primaryText,
            size = 18
        )

        ExperienceText(
            text = description,
            color = colors.secondaryText,
            size = 14
        )

        TechnologyTags(
            technologies = technologies,
            colors = colors
        )

        ExperienceKicker(
            text = deliverySummary,
            color = colors.green
        )
    }
}


@Composable
private fun ProductionHighlight(
    highlight: WorkHighlight,
    colors: PortfolioScreenColors
) {
    val iconRes = when (highlight.type) {
        HighlightType.DELIVERY ->
            R.drawable.ic_experience_layers

        HighlightType.RELIABILITY ->
            R.drawable.ic_experience_shield_check

        HighlightType.COLLABORATION ->
            R.drawable.ic_experience_users

        HighlightType.QUALITY ->
            R.drawable.ic_experience_wrench
    }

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
            ExperienceText(
                text = highlight.title,
                color = colors.primaryText,
                size = 17
            )

            ExperienceText(
                text = highlight.description,
                color = colors.secondaryText,
                size = 14
            )
        }
    }
}


@Composable
private fun EarlierExperienceSection(
    experience: WorkExperience,
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ExperienceSectionHeading(
            title = "Earlier experience",
            colors = colors
        )

        ExperiencePanel(
            colors = colors
        ) {
            ExperienceKicker(
                text = experience.duration,
                color = colors.gold
            )

            ExperienceText(
                text = experience.company,
                color = colors.primaryText,
                size = 24
            )

            ExperienceText(
                text = experience.role,
                color = colors.primaryText,
                size = 17
            )

            ExperienceText(
                text = experience.location,
                color = colors.secondaryText,
                size = 12
            )

            ExperienceText(
                text = experience.description,
                color = colors.secondaryText,
                size = 14
            )

            TechnologyTags(
                technologies = experience.technologies,
                colors = colors
            )
        }
    }
}


@Composable
private fun ExperienceRecognitionSection(
    recognitions: List<Recognition>,
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ExperienceSectionHeading(
            title = "Recognition",
            subtitle = "THE WORK, RECOGNIZED",
            colors = colors
        )

        recognitions.forEach { recognition ->
            ExperienceRecognitionCard(
                recognition = recognition,
                colors = colors
            )
        }
    }
}


@Composable
private fun ExperienceRecognitionCard(
    recognition: Recognition,
    colors: PortfolioScreenColors
) {
    val isWebbyAward =
        recognition.title == "Webby Award"

    val backgroundColor = when (recognition.title) {
        "Webby Award" -> colors.goldSurface
        "Raise the Roof" -> colors.greenSurface
        else -> colors.purpleSurface
    }

    val displayTitle = if (isWebbyAward) {
        "${recognition.title} ${recognition.year}"
    } else {
        "${recognition.title} · ${recognition.year}"
    }

    ExperiencePanel(
        colors = colors,
        backgroundColor = backgroundColor
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                painter = painterResource(
                    R.drawable.ic_trophy
                ),
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = if (isWebbyAward) {
                    colors.gold
                } else {
                    colors.green
                }
            )

            ExperienceText(
                text = displayTitle,
                color = colors.primaryText,
                size = 16,
                modifier = Modifier.weight(1f)
            )
        }

        ExperienceText(
            text = recognition.description,
            color = colors.secondaryText,
            size = 12
        )
    }
}


@Composable
private fun ExperiencePanel(
    colors: PortfolioScreenColors,
    modifier: Modifier = Modifier,
    backgroundColor: Color = colors.surface,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = backgroundColor,
        border = BorderStroke(
            width = 1.dp,
            color = colors.border
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            content = content
        )
    }
}


@Composable
private fun ExperienceSectionHeading(
    title: String,
    colors: PortfolioScreenColors,
    subtitle: String = ""
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ExperienceText(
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
            ExperienceText(
                text = subtitle,
                color = colors.secondaryText,
                size = 9,
                lineHeight = 11.0,
                fontFamily = ExperienceMono,
                modifier = Modifier.alignByBaseline()
            )
        }
    }
}


@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TechnologyTags(
    technologies: List<String>,
    colors: PortfolioScreenColors
) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        technologies.forEach { technology ->
            ExperienceTag(
                label = technology,
                backgroundColor = colors.neutralChip,
                contentColor = colors.secondaryText
            )
        }
    }
}


@Composable
private fun ExperienceTag(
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
        ExperienceText(
            text = label,
            color = contentColor,
            size = 11,
            lineHeight = 13.0
        )
    }
}


@Composable
private fun ExperienceKicker(
    text: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    ExperienceText(
        text = text,
        color = color,
        size = 10,
        lineHeight = 15.0,
        letterSpacing = 1.1,
        fontFamily = ExperienceMono,
        fontWeight = FontWeight.Medium,
        modifier = modifier
    )
}

@Composable
private fun ExperienceText(
    text: String,
    color: Color,
    size: Int,
    modifier: Modifier = Modifier,
    lineHeight: Double = size * 1.55,
    letterSpacing: Double = 0.0,
    fontFamily: FontFamily = ExperienceInter,
    fontWeight: FontWeight = FontWeight.Normal
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        style = TextStyle(
            fontFamily = fontFamily,
            fontSize = size.sp,
            lineHeight = lineHeight.sp,
            letterSpacing = letterSpacing.sp,
            fontWeight = fontWeight,
            platformStyle = PlatformTextStyle(
                includeFontPadding = false
            )
        )
    )
}


@Preview(
    name = "Experience - Light",
    widthDp = 412,
    heightDp = 900,
    showBackground = true
)
@Composable
private fun ExperienceLightPreview() {
    ExperienceScreenPreview(
        isDarkTheme = false
    )
}

@Preview(
    name = "Experience - Dark",
    widthDp = 412,
    heightDp = 900,
    showBackground = true
)
@Composable
private fun ExperienceDarkPreview() {
    ExperienceScreenPreview(
        isDarkTheme = true
    )
}

@Composable
private fun ExperienceScreenPreview(
    isDarkTheme: Boolean
) {
    PortfolioTheme(darkTheme = isDarkTheme) {
        ExperienceScreen(
            currentRole = currentExperience,
            earlierRole = earlierExperience,
            highlights = workHighlights,
            recognitions = recognitionEntries,
            isDarkTheme = isDarkTheme,
            onThemeClick = {}
        )
    }
}


@Preview(
    name = "Current Experience",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun CurrentExperiencePreview() {
    val colors = portfolioScreenColors(false)

    PortfolioTheme(darkTheme = false) {
        Box(
            modifier = Modifier
                .background(colors.background)
                .padding(20.dp)
        ) {
            CurrentExperienceCard(
                experience = currentExperience,
                colors = colors
            )
        }
    }
}


@Preview(
    name = "Business Impact - Light",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun BusinessImpactLightPreview() {
    BusinessImpactPreview(
        isDarkTheme = false
    )
}

@Preview(
    name = "Business Impact - Dark",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun BusinessImpactDarkPreview() {
    BusinessImpactPreview(
        isDarkTheme = true
    )
}

@Composable
private fun BusinessImpactPreview(
    isDarkTheme: Boolean
) {
    val colors = portfolioScreenColors(isDarkTheme)

    PortfolioTheme(darkTheme = isDarkTheme) {
        Box(
            modifier = Modifier
                .background(colors.background)
                .padding(20.dp)
        ) {
            BusinessImpactSection(
                colors = colors
            )
        }
    }
}


@Preview(
    name = "Production Highlight",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun ProductionHighlightPreview() {
    val colors = portfolioScreenColors(true)

    PortfolioTheme(darkTheme = true) {
        Box(
            modifier = Modifier
                .background(colors.background)
                .padding(20.dp)
        ) {
            ProductionHighlight(
                highlight = workHighlights.first(),
                colors = colors
            )
        }
    }
}


@Preview(
    name = "Earlier Experience",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun EarlierExperiencePreview() {
    val colors = portfolioScreenColors(false)

    PortfolioTheme(darkTheme = false) {
        Box(
            modifier = Modifier
                .background(colors.background)
                .padding(20.dp)
        ) {
            EarlierExperienceSection(
                experience = earlierExperience,
                colors = colors
            )
        }
    }
}


@Preview(
    name = "Experience Recognition",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun ExperienceRecognitionPreview() {
    val colors = portfolioScreenColors(true)

    PortfolioTheme(darkTheme = true) {
        Box(
            modifier = Modifier
                .background(colors.background)
                .padding(20.dp)
        ) {
            ExperienceRecognitionSection(
                recognitions = recognitionEntries,
                colors = colors
            )
        }
    }
}