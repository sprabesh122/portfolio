package com.example.portfolio.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class PortfolioScreenColors(
    val background: Color,
    val surface: Color,
    val primaryText: Color,
    val secondaryText: Color,
    val border: Color,
    val green: Color,
    val greenSurface: Color,
    val purple: Color,
    val purpleSurface: Color,
    val gold: Color,
    val goldSurface: Color,
    val neutralChip: Color
)

private val LightPortfolioScreenColors = PortfolioScreenColors(
    background = Color(0xFFF2F4F1),
    surface = LightSurface,
    primaryText = LightPrimaryText,
    secondaryText = LightSecondaryText,
    border = LightBorder,
    green = PortfolioGreen,
    greenSurface = LightGreenSurface,
    purple = PortfolioPurple,
    purpleSurface = LightPurpleSurface,
    gold = Color(0xFF805C12),
    goldSurface = LightYellowSurface,
    neutralChip = Color(0xFFE8EDE8)
)

private val DarkPortfolioScreenColors = PortfolioScreenColors(
    background = DarkBackground,
    surface = DarkSurface,
    primaryText = DarkPrimaryText,
    secondaryText = DarkSecondaryText,
    border = DarkBorder,
    green = Color(0xFF5AE0AB),
    greenSurface = Color(0xFF17382C),
    purple = Color(0xFFC1ACF5),
    purpleSurface = Color(0xFF2B253D),
    gold = Color(0xFFEBC46B),
    goldSurface = Color(0xFF342D1E),
    neutralChip = Color(0xFF22262B)
)

fun portfolioScreenColors(
    isDarkTheme: Boolean
): PortfolioScreenColors = if (isDarkTheme) {
    DarkPortfolioScreenColors
} else {
    LightPortfolioScreenColors
}