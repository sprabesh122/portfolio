package com.example.portfolio.feature.models

/**
 * Types of work highlights.
 * Categorizes achievements by delivery, reliability, collaboration, or quality.
 */
enum class HighlightType {
    DELIVERY,
    RELIABILITY,
    COLLABORATION,
    QUALITY
}

/**
 * Represents a work highlight or achievement.
 * Contains type, title, and description of the highlight.
 */
data class WorkHighlight(
    val type: HighlightType,
    val title: String,
    val description: String
)