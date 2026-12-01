package com.example.portfolio.feature.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.example.portfolio.feature.data.educationEntries
import com.example.portfolio.feature.data.journeyMilestones
import com.example.portfolio.feature.models.AcademicLevel
import com.example.portfolio.feature.models.Education
import com.example.portfolio.feature.models.JourneyMilestone
import com.example.portfolio.feature.models.ResultType
import com.example.portfolio.feature.models.TopBar
import com.example.portfolio.ui.theme.PortfolioScreenColors
import com.example.portfolio.ui.theme.portfolioScreenColors
import com.example.portfolio.ui.theme.PortfolioTheme


private val InterFontFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_bold, FontWeight.Bold)
)

private val RobotoMonoFontFamily = FontFamily(
    Font(R.font.roboto_mono_regular, FontWeight.Normal),
    Font(R.font.roboto_mono_medium, FontWeight.Medium)
)



/**
 * Education screen displaying academic background, education entries, and learning journey milestones.
 *
 * @param educations List of education entries (institution, course, results)
 * @param milestones List of professional journey milestones
 * @param isDarkTheme Whether the app is in dark theme mode
 * @param onThemeClick Callback when theme toggle button is clicked
 * @param onExperienceClick Callback to navigate to experience screen
 * @param modifier Modifier for the screen layout
 */
@Composable
fun EducationScreen(
    educations: List<Education>,
    milestones: List<JourneyMilestone>,
    isDarkTheme: Boolean,
    onThemeClick: () -> Unit,
    onExperienceClick: () -> Unit,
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
            topBar = TopBar(pageName = "Education"),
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
            item(key = "education_introduction") {
                EducationIntroduction(colors = colors)
            }

            item(key = "education_summary") {
                EducationSummary(colors = colors)
            }

            items(
                items = educations,
                key = { it.institution }
            ) { education ->
                EducationCard(
                    education = education,
                    colors = colors
                )
            }

            item(key = "learning_journey") {
                LearningJourneySection(
                    milestones = milestones,
                    colors = colors
                )
            }

            item(key = "experience_section_link") {
                ExperienceSectionLink(
                    colors = colors,
                    onClick = onExperienceClick
                )
            }
        }
    }
}



@Composable
private fun EducationIntroduction(
    colors: PortfolioScreenColors,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        EducationKicker(
            text = "01 / ACADEMIC FOUNDATIONS",
            color = colors.green
        )

        EducationText(
            text = "Learning that\nshapes the work.",
            color = colors.primaryText,
            size = 38,
            lineHeight = 42.56,
            letterSpacing = -1.0
        )

        EducationText(
            text = "Two academic chapters. A foundation in computer science, carried into production Android engineering.",
            color = colors.secondaryText,
            size = 14
        )
    }
}



@Composable
private fun EducationSummary(
    colors: PortfolioScreenColors,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        EducationTag(
            label = "Computer Science",
            backgroundColor = colors.greenSurface,
            contentColor = colors.green
        )

        EducationTag(
            label = "2018 — 2024",
            backgroundColor = colors.neutralChip,
            contentColor = colors.secondaryText
        )
    }
}



@Composable
private fun EducationCard(
    education: Education,
    colors: PortfolioScreenColors,
    modifier: Modifier = Modifier
) {
    val isUndergraduate =
        education.academicLevel == AcademicLevel.UNDERGRADUATE

    val accentColor = if (isUndergraduate) {
        colors.purple
    } else {
        colors.gold
    }

    val accentSurface = if (isUndergraduate) {
        colors.purpleSurface
    } else {
        colors.goldSurface
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = colors.surface,
        border = BorderStroke(
            width = 1.dp,
            color = colors.border
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            InstitutionIdentity(
                education = education,
                accentColor = accentColor,
                accentSurface = accentSurface,
                secondaryTextColor = colors.secondaryText
            )

            EducationText(
                text = education.institution,
                color = colors.primaryText,
                size = if (isUndergraduate) 28 else 26,
                lineHeight = if (isUndergraduate) {
                    31.36
                } else {
                    40.3
                },
                letterSpacing = if (isUndergraduate) {
                    -1.0
                } else {
                    0.0
                }
            )

            EducationText(
                text = education.course,
                color = colors.primaryText,
                size = 17
            )

            if (education.qualification.isNotBlank()) {
                EducationText(
                    text = education.qualification,
                    color = colors.secondaryText,
                    size = 14
                )
            }

            AcademicPerformance(
                education = education,
                accentColor = accentColor,
                accentSurface = accentSurface,
                secondaryTextColor = colors.secondaryText
            )
        }
    }
}



@Composable
private fun InstitutionIdentity(
    education: Education,
    accentColor: Color,
    accentSurface: Color,
    secondaryTextColor: Color,
    modifier: Modifier = Modifier
) {
    val isUndergraduate =
        education.academicLevel == AcademicLevel.UNDERGRADUATE

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(
                    color = accentSurface,
                    shape = RoundedCornerShape(14.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isUndergraduate) {
                Icon(
                    painter = painterResource(
                        R.drawable.ic_education_graduation_cap
                    ),
                    contentDescription = null,
                    modifier = Modifier.size(26.dp),
                    tint = accentColor
                )
            } else {
                EducationText(
                    text = "KMC",
                    color = accentColor,
                    size = 13,
                    lineHeight = 16.0,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            EducationKicker(
                text = when (education.academicLevel) {
                    AcademicLevel.UNDERGRADUATE ->
                        "UNDERGRADUATE"

                    AcademicLevel.HIGHER_SECONDARY ->
                        "HIGHER SECONDARY"
                },
                color = accentColor
            )

            EducationText(
                text = education.duration,
                color = secondaryTextColor,
                size = 12
            )
        }

        if (education.qualificationAbbreviation.isNotBlank()) {
            EducationTag(
                label = education.qualificationAbbreviation,
                backgroundColor = accentSurface,
                contentColor = accentColor
            )
        }
    }
}



@Composable
private fun AcademicPerformance(
    education: Education,
    accentColor: Color,
    accentSurface: Color,
    secondaryTextColor: Color,
    modifier: Modifier = Modifier
) {
    val resultLabel = when (education.resultType) {
        ResultType.CGPA -> "FINAL CGPA"
        ResultType.PERCENTAGE -> "FINAL PERCENTAGE"
    }

    val resultDescription = when (education.resultType) {
        ResultType.CGPA ->
            "Cumulative grade point average"

        ResultType.PERCENTAGE ->
            "Academic result"
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = accentSurface,
                shape = RoundedCornerShape(14.dp)
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        EducationKicker(
            text = resultLabel,
            color = accentColor
        )

        EducationText(
            text = education.result,
            color = accentColor,
            size = 36,
            lineHeight = 40.32,
            letterSpacing = -1.0
        )

        EducationText(
            text = resultDescription,
            color = secondaryTextColor,
            size = 12
        )
    }
}



@Composable
private fun EducationTag(
    label: String,
    backgroundColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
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
        EducationText(
            text = label,
            color = contentColor,
            size = 11,
            lineHeight = 13.0
        )
    }
}



@Composable
private fun LearningJourneySection(
    milestones: List<JourneyMilestone>,
    colors: PortfolioScreenColors,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            EducationText(
                text = "Learning journey",
                color = colors.primaryText,
                size = 20,
                lineHeight = 24.0,
                letterSpacing = -0.5,
                modifier = Modifier
                    .weight(1f)
                    .alignByBaseline()
            )

            EducationText(
                text = "2018 → PRESENT",
                color = colors.secondaryText,
                size = 9,
                lineHeight = 11.0,
                fontFamily = RobotoMonoFontFamily,
                modifier = Modifier.alignByBaseline()
            )
        }

        milestones.forEachIndexed { index, milestone ->
            JourneyMilestoneCard(
                milestone = milestone,
                isLatest = index == milestones.lastIndex,
                colors = colors
            )
        }
    }
}



@Composable
private fun JourneyMilestoneCard(
    milestone: JourneyMilestone,
    isLatest: Boolean,
    colors: PortfolioScreenColors,
    modifier: Modifier = Modifier
) {
    val indicatorColor = if (isLatest) {
        colors.green
    } else {
        colors.purple
    }

    val cardBackground = if (isLatest) {
        colors.greenSurface
    } else {
        colors.surface
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        
        Column(
            modifier = Modifier
                .width(24.dp)
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                painter = painterResource(
                    if (isLatest) {
                        R.drawable.ic_education_milestone_current
                    } else {
                        R.drawable.ic_education_milestone
                    }
                ),
                contentDescription = null,
                modifier = Modifier.size(12.dp),
                tint = indicatorColor
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .width(1.dp)
                    .background(colors.border)
            )
        }

        Surface(
            modifier = Modifier.weight(1f),
            color = cardBackground,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(
                width = 1.dp,
                color = colors.border
            )
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                EducationKicker(
                    text = milestone.year,
                    color = if (isLatest) {
                        colors.green
                    } else {
                        colors.secondaryText
                    }
                )

                EducationText(
                    text = milestone.title,
                    color = colors.primaryText,
                    size = 14
                )

                EducationText(
                    text = milestone.description,
                    color = colors.secondaryText,
                    size = 12
                )
            }
        }
    }
}



@Composable
private fun ExperienceSectionLink(
    colors: PortfolioScreenColors,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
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
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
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
                    painter = painterResource(
                        R.drawable.ic_education_briefcase
                    ),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = colors.green
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                EducationText(
                    text = "See the work that followed",
                    color = colors.primaryText,
                    size = 14
                )

                EducationText(
                    text = "Delivery, ownership & impact · Experience",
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
private fun EducationKicker(
    text: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    EducationText(
        text = text,
        color = color,
        size = 10,
        lineHeight = 15.0,
        letterSpacing = 1.1,
        fontFamily = RobotoMonoFontFamily,
        fontWeight = FontWeight.Medium,
        modifier = modifier
    )
}

@Composable
private fun EducationText(
    text: String,
    color: Color,
    size: Int,
    modifier: Modifier = Modifier,
    lineHeight: Double = size * 1.55,
    letterSpacing: Double = 0.0,
    fontFamily: FontFamily = InterFontFamily,
    fontWeight: FontWeight = FontWeight.Normal
) {
    Text(
        text = text,
        color = color,
        modifier = modifier,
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
    name = "Education - Light",
    widthDp = 412,
    heightDp = 900,
    showBackground = true
)
@Composable
private fun EducationLightPreview() {
    PortfolioTheme(darkTheme = false) {
        EducationScreen(
            educations = educationEntries,
            milestones = journeyMilestones,
            isDarkTheme = false,
            onThemeClick = {},
            onExperienceClick = {}
        )
    }
}

@Preview(
    name = "Education - Dark",
    widthDp = 412,
    heightDp = 900,
    showBackground = true
)
@Composable
private fun EducationDarkPreview() {
    PortfolioTheme(darkTheme = true) {
        EducationScreen(
            educations = educationEntries,
            milestones = journeyMilestones,
            isDarkTheme = true,
            onThemeClick = {},
            onExperienceClick = {}
        )
    }
}



@Preview(
    name = "Academic Card - Undergraduate",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun UndergraduateCardPreview() {
    PortfolioTheme(darkTheme = false) {
        EducationCard(
            education = educationEntries.first(),
            colors = portfolioScreenColors(false),
            modifier = Modifier.padding(20.dp)
        )
    }
}

@Preview(
    name = "Academic Card - Higher Secondary",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun HigherSecondaryCardPreview() {
    PortfolioTheme(darkTheme = true) {
        EducationCard(
            education = educationEntries.last(),
            colors = portfolioScreenColors(true),
            modifier = Modifier.padding(20.dp)
        )
    }
}

@Preview(
    name = "Learning Journey",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun LearningJourneyPreview() {
    PortfolioTheme(darkTheme = true) {
        LearningJourneySection(
            milestones = journeyMilestones,
            colors = portfolioScreenColors(true),
            modifier = Modifier
                .background(portfolioScreenColors(true).background)
                .padding(20.dp)
        )
    }
}