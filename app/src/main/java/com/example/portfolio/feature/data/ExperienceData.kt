package com.example.portfolio.feature.data

import com.example.portfolio.feature.models.HighlightType
import com.example.portfolio.feature.models.WorkExperience
import com.example.portfolio.feature.models.WorkHighlight

/**
 * Current work experience at Lowe's India.
 */
val currentExperience = WorkExperience(
    company = "Lowe’s India",
    role = "Software Engineer (Android)",
    duration = "JUN 2024 – PRESENT",
    location = "Bengaluru, Karnataka",
    description = "",
    technologies = listOf(
        "Kotlin",
        "Jetpack Compose",
        "Android"
    )
)

/**
 * Earlier work experience at Digit Insurance.
 */
val earlierExperience = WorkExperience(
    company = "Digit Insurance",
    role = "Data Engineer Intern",
    duration = "JUN–JUL 2023 / INTERNSHIP",
    location = "Bengaluru, Karnataka",
    description = "Built a FastAPI/PostgreSQL service for real-time GSTIN retrieval. Removed a third-party dependency to improve reliability.",
    technologies = listOf(
        "FastAPI",
        "Python",
        "PostgreSQL"
    )
)

/**
 * Professional work highlights and achievements.
 * Categorized by delivery, reliability, collaboration, and quality.
 */
val workHighlights = listOf(
    WorkHighlight(
        type = HighlightType.DELIVERY,
        title = "10+ features across Cart, PDP & PLP",
        description = "Delivered scalable, production-grade experiences with Kotlin and Jetpack Compose."
    ),
    WorkHighlight(
        type = HighlightType.RELIABILITY,
        title = "Zero post-release P0 issues",
        description = "Stable delivery supported by automated testing, code reviews, CI/CD and production debugging."
    ),
    WorkHighlight(
        type = HighlightType.COLLABORATION,
        title = "One release. Many teams.",
        description = "Partnered with backend, iOS, product and design on API contracts, dependencies and major releases, including BFCM."
    ),
    WorkHighlight(
        type = HighlightType.QUALITY,
        title = "Quality beyond the feature",
        description = "Resolved critical issues, improved performance and reduced technical debt to keep the Android codebase maintainable."
    )
)