package com.example.portfolio.feature.models

/**
 * Academic education levels.
 */
enum class AcademicLevel {
    UNDERGRADUATE,
    HIGHER_SECONDARY
}

/**
 * Types of academic results.
 */
enum class ResultType {
    CGPA,
    PERCENTAGE
}

/**
 * Represents an education entry.
 * Contains institution, academic level, duration, course, qualification, and result details.
 */
data class Education(
    val institution: String,
    val academicLevel: AcademicLevel,
    val duration: String,
    val course: String,
    val qualification: String,
    val qualificationAbbreviation: String,
    val resultType: ResultType,
    val result: String
)