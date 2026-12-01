package com.example.portfolio.feature.data

import com.example.portfolio.feature.models.AboutProfile
import com.example.portfolio.feature.models.ContactLink
import com.example.portfolio.feature.models.ContactType
import com.example.portfolio.feature.models.SkillCategory
import com.example.portfolio.feature.models.WorkPrinciple

/**
 * Profile information for the About screen.
 * Contains name, role, introduction, and description.
 */
val aboutProfile = AboutProfile(
    name = "Prabesh Kumar Sah",
    role = "Android Developer",
    introduction = "I’m an Android Developer with 2+ years of experience building scalable, production-grade apps with Kotlin and Jetpack Compose.",
    description = "At Lowe’s India, I take features from API contracts through implementation, testing and stable rollout, working with backend, iOS, product and design."
)

/**
 * Work principles that guide professional approach.
 * Each principle has a title and description.
 */
val workPrinciples = listOf(
    WorkPrinciple(
        title = "Own the whole feature",
        description = "Technical spike, API contract, implementation and production follow-through."
    ),
    WorkPrinciple(
        title = "Build for the next change",
        description = "MVVM, Clean Architecture and clear module boundaries support maintainable systems."
    ),
    WorkPrinciple(
        title = "Make quality part of delivery",
        description = "Performance, code reviews, testing, debugging and technical-debt reduction."
    )
)

/**
 * Skill categories organized by domain.
 * Each category contains a list of related skills/technologies.
 */
val skillCategories = listOf(
    SkillCategory(
        title = "ANDROID & UI",
        skills = listOf(
            "Kotlin",
            "Jetpack Compose",
            "Android SDK / Jetpack",
            "Coroutines / Flow",
            "LiveData",
            "ViewModel",
            "Navigation Compose"
        )
    ),
    SkillCategory(
        title = "ARCHITECTURE",
        skills = listOf(
            "MVVM",
            "Clean Architecture",
            "Repository Pattern",
            "Hilt",
            "Modularization"
        )
    ),
    SkillCategory(
        title = "NETWORK & PERSISTENCE",
        skills = listOf(
            "Retrofit",
            "OkHttp",
            "REST APIs",
            "Room",
            "DataStore"
        )
    ),
    SkillCategory(
        title = "DELIVERY & COLLABORATION",
        skills = listOf(
            "Git",
            "GitHub",
            "Agile",
            "Figma",
            "API contracts",
            "GitHub Actions",
            "Firebase"
        )
    ),
    SkillCategory(
        title = "BEYOND ANDROID",
        skills = listOf(
            "FastAPI",
            "Python",
            "PostgreSQL"
        )
    )
)

/**
 * Contact information links.
 * Each link has a type (EMAIL, PHONE, LINKEDIN), label, and value.
 */
val contactLinks = listOf(
    ContactLink(
        type = ContactType.EMAIL,
        label = "Email",
        value = "sprabesh122@gmail.com"
    ),
    ContactLink(
        type = ContactType.PHONE,
        label = "Phone",
        value = "+91 8434838327"
    ),
    ContactLink(
        type = ContactType.LINKEDIN,
        label = "LinkedIn",
        value = "linkedin.com/in/sprabesh122"
    )
)