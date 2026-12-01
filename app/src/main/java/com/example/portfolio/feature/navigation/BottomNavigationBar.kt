package com.example.portfolio.feature.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.portfolio.R
import com.example.portfolio.ui.theme.DarkNavigationSelectedContent
import com.example.portfolio.ui.theme.DarkNavigationSelectedSurface
import com.example.portfolio.ui.theme.PortfolioTheme

private val NavigationFontFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_bold, FontWeight.Bold)
)

/**
 * Bottom navigation bar for the Portfolio application.
 * Displays navigation items with icons and labels, handles selection state.
 *
 * @param items List of navigation items to display
 * @param selectedDestination Currently selected destination
 * @param isDarkTheme Whether the app is in dark theme mode
 * @param onItemClick Callback when an item is clicked
 * @param modifier Modifier for the bottom navigation bar
 * @param backgroundColor Background color for the navigation bar
 */
@Composable
fun BottomNavigationBar(
    items: List<BottomNavItem>,
    selectedDestination: Destination?,
    isDarkTheme: Boolean,
    onItemClick: (Destination) -> Unit,
    modifier: Modifier = Modifier,
    backgroundColor: Color = MaterialTheme.colorScheme.background
) {
    val shape = RoundedCornerShape(100.dp)

    val selectedContentColor = if (isDarkTheme) {
        DarkNavigationSelectedContent
    } else {
        PortfolioTheme.colors.green
    }

    val selectedBackgroundColor = if (isDarkTheme) {
        DarkNavigationSelectedSurface
    } else {
        PortfolioTheme.colors.greenSurface
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(backgroundColor)
            .navigationBarsPadding()
            .padding(
                start = 12.dp,
                end = 12.dp,
                top = 8.dp,
                bottom = 12.dp
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(76.dp)
                .dropShadow(
                    shape = shape,
                    shadow = Shadow(
                        radius = 20.dp,
                        color = Color.Black.copy(alpha = 0.14f),
                        offset = DpOffset(0.dp, 6.dp)
                    )
                )
                .clip(shape)
                .background(MaterialTheme.colorScheme.surface)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline,
                    shape = shape
                )
                .padding(
                    start = 6.dp,
                    end = 6.dp,
                    top = 6.dp,
                    bottom = 8.dp
                )
                .selectableGroup()
        ) {
            items.forEach { item ->
                val isSelected =
                    selectedDestination == item.destination

                val contentColor = if (isSelected) {
                    selectedContentColor
                } else {
                    PortfolioTheme.colors.secondaryText
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(62.dp)
                        .clip(shape)
                        .background(
                            if (isSelected) {
                                selectedBackgroundColor
                            } else {
                                Color.Transparent
                            }
                        )
                        .selectable(
                            selected = isSelected,
                            role = Role.Tab,
                            onClick = {
                                onItemClick(item.destination)
                            }
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(
                        space = 5.dp,
                        alignment = Alignment.CenterVertically
                    )
                ) {
                    Icon(
                        painter = painterResource(item.iconRes),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = contentColor
                    )

                    Text(
                        text = item.label,
                        color = contentColor,
                        maxLines = 1,
                        softWrap = false,
                        style = TextStyle(
                            fontFamily = NavigationFontFamily,
                            fontSize = 10.sp,
                            lineHeight = 12.sp,
                            letterSpacing = 0.sp,
                            fontWeight = if (isSelected) {
                                FontWeight.Bold
                            } else {
                                FontWeight.Normal
                            },
                            platformStyle = PlatformTextStyle(
                                includeFontPadding = false
                            )
                        )
                    )
                }
            }
        }
    }
}

@Preview(
    name = "Bottom Navigation - Light",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun BottomNavigationLightPreview() {
    PortfolioTheme(darkTheme = false) {
        BottomNavigationBar(
            items = bottomNavItems,
            selectedDestination = Destination.Home,
            isDarkTheme = false,
            onItemClick = {}
        )
    }
}

@Preview(
    name = "Bottom Navigation - Dark",
    widthDp = 412,
    showBackground = true
)
@Composable
private fun BottomNavigationDarkPreview() {
    PortfolioTheme(darkTheme = true) {
        BottomNavigationBar(
            items = bottomNavItems,
            selectedDestination = Destination.Home,
            isDarkTheme = true,
            onItemClick = {}
        )
    }
}