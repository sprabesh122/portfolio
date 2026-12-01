package com.example.portfolio.feature.models

/**
 * Represents a work principle or philosophy.
 * Contains a title and description of the principle.
 */
data class WorkPrinciple(
    val title: String,
    val description: String
)

/**
 * Represents a category of skills.
 * Contains a title and a list of related skills/technologies.
 */
data class SkillCategory(
    val title: String,
    val skills: List<String>
)

/**
 * Types of contact information.
 */
enum class ContactType {
    EMAIL,
    PHONE,
    LINKEDIN
}

/**
 * Represents a contact link with type, label, and value.
 */
data class ContactLink(
    val type: ContactType,
    val label: String,
    val value: String
)

/**
 * Profile information for the About screen.
 * Contains name, role, introduction, and description.
 */
data class AboutProfile(
    val name: String,
    val role: String,
    val introduction: String,
    val description: String
)