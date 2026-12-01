package com.example.portfolio.feature.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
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
import com.example.portfolio.feature.data.aboutProfile
import com.example.portfolio.feature.data.contactLinks
import com.example.portfolio.feature.data.skillCategories
import com.example.portfolio.feature.data.workPrinciples
import com.example.portfolio.feature.models.AboutProfile
import com.example.portfolio.feature.models.ContactLink
import com.example.portfolio.feature.models.ContactType
import com.example.portfolio.feature.models.SkillCategory
import com.example.portfolio.feature.models.TopBar
import com.example.portfolio.feature.models.WorkPrinciple
import com.example.portfolio.ui.theme.PortfolioScreenColors
import com.example.portfolio.ui.theme.PortfolioTheme
import com.example.portfolio.ui.theme.PortfolioThemeMode
import com.example.portfolio.ui.theme.portfolioScreenColors

private val AboutInter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_bold, FontWeight.Bold)
)

private val AboutMono = FontFamily(
    Font(R.font.roboto_mono_regular, FontWeight.Normal),
    Font(R.font.roboto_mono_medium, FontWeight.Medium)
)


/**
 * About screen displaying profile information, work principles, skills, contact options, and theme settings.
 *
 * @param profile Detailed profile information including introduction and description
 * @param principles List of work philosophy/principles
 * @param categories List of skill categories with associated technologies
 * @param contacts List of contact links (email, phone, LinkedIn)
 * @param themeMode Current theme mode selection
 * @param isDarkTheme Whether the app is in dark theme mode
 * @param onThemeClick Callback when theme toggle button is clicked
 * @param onThemeModeChange Callback when theme mode is explicitly changed
 * @param onContactClick Callback when a contact link is clicked
 * @param modifier Modifier for the screen layout
 */
@Composable
fun AboutScreen(
    profile: AboutProfile,
    principles: List<WorkPrinciple>,
    categories: List<SkillCategory>,
    contacts: List<ContactLink>,
    themeMode: PortfolioThemeMode,
    isDarkTheme: Boolean,
    onThemeClick: () -> Unit,
    onThemeModeChange: (PortfolioThemeMode) -> Unit,
    onContactClick: (ContactLink) -> Unit,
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
            topBar = TopBar(pageName = "About"),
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
            item(key = "about_introduction") {
                AboutIntroduction(colors)
            }

            item(key = "about_profile") {
                AboutProfileCard(
                    profile = profile,
                    colors = colors
                )
            }

            item(key = "work_approach") {
                AboutWorkApproach(
                    principles = principles,
                    colors = colors
                )
            }

            item(key = "toolkit") {
                AboutToolkit(
                    categories = categories,
                    colors = colors
                )
            }

            item(key = "contact") {
                AboutContactSection(
                    contacts = contacts,
                    colors = colors,
                    onContactClick = onContactClick
                )
            }

            item(key = "appearance") {
                AppearanceSection(
                    themeMode = themeMode,
                    colors = colors,
                    onThemeModeChange = onThemeModeChange
                )
            }

            item(key = "footer") {
                AboutKicker(
                    text = "KOTLIN AT THE CORE. PEOPLE AT THE CENTER.",
                    color = colors.secondaryText
                )
            }
        }
    }
}


@Composable
private fun AboutIntroduction(
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        AboutKicker(
            text = "04 / THE ENGINEER BEHIND THE UI",
            color = colors.green
        )

        AboutText(
            text = "Care in the details.\nClarity at scale.",
            color = colors.primaryText,
            size = 38,
            lineHeight = 42.56,
            letterSpacing = -1.0
        )

        AboutText(
            text = "Android development with ownership, maintainable architecture and performance at the core.",
            color = colors.secondaryText,
            size = 14
        )
    }
}


@Composable
private fun AboutProfileCard(
    profile: AboutProfile,
    colors: PortfolioScreenColors
) {
    AboutPanel(colors = colors) {
        Box(
            modifier = Modifier
                .size(92.dp)
                .background(
                    color = colors.greenSurface,
                    shape = RoundedCornerShape(24.dp)
                )
                .border(
                    width = 1.dp,
                    color = colors.green,
                    shape = RoundedCornerShape(24.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            AboutText(
                text = "PS",
                color = colors.green,
                size = 40,
                lineHeight = 48.0,
                letterSpacing = -3.0
            )
        }

        AboutText(
            text = profile.name,
            color = colors.primaryText,
            size = 28,
            lineHeight = 31.36,
            letterSpacing = -1.0
        )

        AboutTag(
            label = profile.role,
            backgroundColor = colors.greenSurface,
            contentColor = colors.green
        )

        AboutText(
            text = profile.introduction,
            color = colors.secondaryText,
            size = 14
        )

        AboutText(
            text = profile.description,
            color = colors.secondaryText,
            size = 14
        )
    }
}


@Composable
private fun AboutWorkApproach(
    principles: List<WorkPrinciple>,
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        AboutSectionHeading(
            title = "How I approach the work",
            colors = colors
        )

        principles.forEach { principle ->
            AboutPrincipleRow(
                principle = principle,
                colors = colors
            )
        }
    }
}

@Composable
private fun AboutPrincipleRow(
    principle: WorkPrinciple,
    colors: PortfolioScreenColors
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            painter = painterResource(
                R.drawable.ic_about_check
            ),
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = colors.green
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            AboutText(
                text = principle.title,
                color = colors.primaryText,
                size = 17
            )

            AboutText(
                text = principle.description,
                color = colors.secondaryText,
                size = 14
            )
        }
    }
}


@Composable
private fun AboutToolkit(
    categories: List<SkillCategory>,
    colors: PortfolioScreenColors
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        AboutSectionHeading(
            title = "The toolkit",
            subtitle = "ANDROID + BEYOND",
            colors = colors
        )

        categories.forEach { category ->
            SkillCategoryCard(
                category = category,
                colors = colors
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SkillCategoryCard(
    category: SkillCategory,
    colors: PortfolioScreenColors
) {
    AboutPanel(colors = colors) {
        AboutKicker(
            text = category.title,
            color = colors.green
        )

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            category.skills.forEach { skill ->
                AboutTag(
                    label = skill,
                    backgroundColor = colors.neutralChip,
                    contentColor = colors.secondaryText
                )
            }
        }
    }
}


@Composable
private fun AboutContactSection(
    contacts: List<ContactLink>,
    colors: PortfolioScreenColors,
    onContactClick: (ContactLink) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        AboutKicker(
            text = "LET’S CONNECT",
            color = colors.green
        )

        AboutText(
            text = "Good products start with a conversation.",
            color = colors.primaryText,
            size = 28,
            lineHeight = 31.36,
            letterSpacing = -1.0
        )

        contacts.forEach { contact ->
            AboutContactRow(
                contact = contact,
                colors = colors,
                onClick = {
                    onContactClick(contact)
                }
            )
        }
    }
}

@Composable
private fun AboutContactRow(
    contact: ContactLink,
    colors: PortfolioScreenColors,
    onClick: () -> Unit
) {
    val iconRes = when (contact.type) {
        ContactType.EMAIL -> R.drawable.ic_about_mail
        ContactType.PHONE -> R.drawable.ic_about_phone
        ContactType.LINKEDIN -> R.drawable.ic_about_linkedin
    }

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
                AboutText(
                    text = contact.label,
                    color = colors.primaryText,
                    size = 14
                )

                AboutText(
                    text = contact.value,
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
private fun AppearanceSection(
    themeMode: PortfolioThemeMode,
    colors: PortfolioScreenColors,
    onThemeModeChange: (PortfolioThemeMode) -> Unit
) {
    AboutPanel(colors = colors) {
        AboutKicker(
            text = "APPEARANCE",
            color = colors.green
        )

        AboutText(
            text = "A comfortable reading experience, day or night.",
            color = colors.secondaryText,
            size = 12
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .selectableGroup(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            PortfolioThemeMode.entries.forEach { mode ->
                ThemeOption(
                    mode = mode,
                    isSelected = mode == themeMode,
                    colors = colors,
                    onClick = {
                        onThemeModeChange(mode)
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun ThemeOption(
    mode: PortfolioThemeMode,
    isSelected: Boolean,
    colors: PortfolioScreenColors,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(100.dp)

    val label = when (mode) {
        PortfolioThemeMode.SYSTEM -> "System"
        PortfolioThemeMode.LIGHT -> "Light"
        PortfolioThemeMode.DARK -> "Dark"
    }

    Box(
        modifier = modifier
            .height(48.dp)
            .clip(shape)
            .background(
                if (isSelected) {
                    colors.greenSurface
                } else {
                    colors.neutralChip
                }
            )
            .border(
                width = 1.dp,
                color = if (isSelected) {
                    colors.green
                } else {
                    colors.border
                },
                shape = shape
            )
            .selectable(
                selected = isSelected,
                role = Role.RadioButton,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        AboutText(
            text = if (isSelected) "✓ $label" else label,
            color = if (isSelected) {
                colors.green
            } else {
                colors.secondaryText
            },
            size = 12,
            lineHeight = 15.0,
            fontWeight = if (isSelected) {
                FontWeight.Bold
            } else {
                FontWeight.Normal
            }
        )
    }
}


@Composable
private fun AboutPanel(
    colors: PortfolioScreenColors,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = colors.surface,
        shape = RoundedCornerShape(20.dp),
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
private fun AboutSectionHeading(
    title: String,
    colors: PortfolioScreenColors,
    subtitle: String = ""
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AboutText(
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
            AboutText(
                text = subtitle,
                color = colors.secondaryText,
                size = 9,
                lineHeight = 11.0,
                fontFamily = AboutMono,
                modifier = Modifier.alignByBaseline()
            )
        }
    }
}


@Composable
private fun AboutTag(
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
        AboutText(
            text = label,
            color = contentColor,
            size = 11,
            lineHeight = 13.0
        )
    }
}


@Composable
private fun AboutKicker(
    text: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    AboutText(
        text = text,
        color = color,
        size = 10,
        lineHeight = 15.0,
        letterSpacing = 1.1,
        fontFamily = AboutMono,
        fontWeight = FontWeight.Medium,
        modifier = modifier
    )
}

@Composable
private fun AboutText(
    text: String,
    color: Color,
    size: Int,
    modifier: Modifier = Modifier,
    lineHeight: Double = size * 1.55,
    letterSpacing: Double = 0.0,
    fontFamily: FontFamily = AboutInter,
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
    name = "About - Light",
    widthDp = 412,
    heightDp = 900,
    showBackground = true
)
@Composable
private fun AboutLightPreview() {
    PortfolioTheme(darkTheme = false) {
        AboutScreen(
            profile = aboutProfile,
            principles = workPrinciples,
            categories = skillCategories,
            contacts = contactLinks,
            themeMode = PortfolioThemeMode.LIGHT,
            isDarkTheme = false,
            onThemeClick = {},
            onThemeModeChange = {},
            onContactClick = {}
        )
    }
}

@Preview(
    name = "About - Dark",
    widthDp = 412,
    heightDp = 900,
    showBackground = true
)
@Composable
private fun AboutDarkPreview() {
    PortfolioTheme(darkTheme = true) {
        AboutScreen(
            profile = aboutProfile,
            principles = workPrinciples,
            categories = skillCategories,
            contacts = contactLinks,
            themeMode = PortfolioThemeMode.DARK,
            isDarkTheme = true,
            onThemeClick = {},
            onThemeModeChange = {},
            onContactClick = {}
        )
    }
}


@Preview(
    name = "About Profile",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun AboutProfilePreview() {
    PortfolioTheme(darkTheme = false) {
        Box(modifier = Modifier.padding(20.dp)) {
            AboutProfileCard(
                profile = aboutProfile,
                colors = portfolioScreenColors(false)
            )
        }
    }
}

@Preview(
    name = "Toolkit",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun AboutToolkitPreview() {
    PortfolioTheme(darkTheme = true) {
        Box(
            modifier = Modifier
                .background(portfolioScreenColors(true).background)
                .padding(20.dp)
        ) {
            AboutToolkit(
                categories = skillCategories,
                colors = portfolioScreenColors(true)
            )
        }
    }
}

@Preview(
    name = "Contact",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun AboutContactPreview() {
    PortfolioTheme(darkTheme = false) {
        Box(
            modifier = Modifier
                .background(portfolioScreenColors(false).background)
                .padding(20.dp)
        ) {
            AboutContactSection(
                contacts = contactLinks,
                colors = portfolioScreenColors(false),
                onContactClick = {}
            )
        }
    }
}

@Preview(
    name = "Appearance",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun AppearancePreview() {
    PortfolioTheme(darkTheme = true) {
        Box(modifier = Modifier.padding(20.dp)) {
            AppearanceSection(
                themeMode = PortfolioThemeMode.DARK,
                colors = portfolioScreenColors(true),
                onThemeModeChange = {}
            )
        }
    }
}