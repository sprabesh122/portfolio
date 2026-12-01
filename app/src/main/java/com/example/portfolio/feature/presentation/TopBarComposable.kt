package com.example.portfolio.feature.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.portfolio.R
import com.example.portfolio.feature.models.TopBar
import com.example.portfolio.ui.theme.PortfolioTheme
import com.example.portfolio.ui.theme.portfolioScreenColors

private val TopBarInter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_bold, FontWeight.Bold)
)

private val TopBarMono = FontFamily(
    Font(R.font.roboto_mono_regular)
)

/**
 * Displays the shared application header containing the portfolio
 * monogram, current page name and theme toggle.
 *
 * The appearance is derived from the current application theme
 * to maintain consistent colors across all destinations.
 *
 * @param topBar Information containing the current page name.
 * @param isDarkTheme Whether the application is displaying its dark theme.
 * @param onThemeClick Callback invoked when the theme toggle is clicked.
 */
@Composable
fun TopBarComposable(
    topBar: TopBar,
    isDarkTheme: Boolean,
    onThemeClick: () -> Unit
) {
    val colors = portfolioScreenColors(isDarkTheme)
    val monogramShape = RoundedCornerShape(12.dp)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = colors.greenSurface,
                        shape = monogramShape
                    )
                    .border(
                        width = 1.dp,
                        color = colors.green,
                        shape = monogramShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "PS",
                    color = colors.green,
                    fontSize = 17.sp,
                    fontFamily = TopBarInter,
                    fontWeight = FontWeight.Normal,
                    letterSpacing = (-1).sp
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(1.dp)
            ) {
                Text(
                    text = topBar.pageName,
                    color = colors.primaryText,
                    fontFamily = TopBarInter,
                    fontSize = 14.sp,
                    lineHeight = 17.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = "PRABESH / ANDROID",
                    color = colors.secondaryText,
                    fontSize = 9.sp,
                    lineHeight = 12.sp,
                    letterSpacing = 0.8.sp,
                    fontFamily = TopBarMono,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Row(
            modifier = Modifier
                .width(72.dp)
                .height(48.dp)
                .clip(CircleShape)
                .background(colors.surface)
                .border(
                    width = 1.dp,
                    color = colors.border,
                    shape = CircleShape
                )
                .clickable(
                    role = Role.Button,
                    onClick = onThemeClick
                )
                .padding(horizontal = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(
                space = 6.dp,
                alignment = Alignment.CenterHorizontally
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(
                    if (isDarkTheme) {
                        R.drawable.ic_moon
                    } else {
                        R.drawable.ic_sun
                    }
                ),
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = colors.green
            )

            Text(
                text = if (isDarkTheme) "Dark" else "Light",
                color = colors.primaryText,
                fontFamily = TopBarInter,
                fontSize = 11.sp,
                lineHeight = 13.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Preview(
    name = "Top Bar - Light",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun TopBarLightPreview() {
    PortfolioTheme(darkTheme = false) {
        Box(
            modifier = Modifier.background(
                portfolioScreenColors(false).background
            )
        ) {
            TopBarComposable(
                topBar = TopBar(pageName = "Portfolio"),
                isDarkTheme = false,
                onThemeClick = {}
            )
        }
    }
}

@Preview(
    name = "Top Bar - Dark",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun TopBarDarkPreview() {
    PortfolioTheme(darkTheme = true) {
        Box(
            modifier = Modifier.background(
                portfolioScreenColors(true).background
            )
        ) {
            TopBarComposable(
                topBar = TopBar(pageName = "Portfolio"),
                isDarkTheme = true,
                onThemeClick = {}
            )
        }
    }
}