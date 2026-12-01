package com.example.portfolio.feature.models

/**
 * Represents a work experience entry.
 * Contains company, role, duration, location, description, and technologies used.
 */
data class WorkExperience(
    val company: String,
    val role: String,
    val duration: String,
    val location: String,
    val description: String,
    val technologies: List<String>
)