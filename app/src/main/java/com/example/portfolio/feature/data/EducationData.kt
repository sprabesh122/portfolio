package com.example.portfolio.feature.data

import com.example.portfolio.feature.models.AcademicLevel
import com.example.portfolio.feature.models.Education
import com.example.portfolio.feature.models.JourneyMilestone
import com.example.portfolio.feature.models.ResultType

/**
 * Academic education entries.
 * Contains undergraduate and higher secondary education details.
 */
val educationEntries = listOf(
    Education(
        institution = "NIT Rourkela",
        academicLevel = AcademicLevel.UNDERGRADUATE,
        duration = "Dec 2020 – Jun 2024",
        course = "Computer Science & Engineering",
        qualification = "Bachelor of Technology",
        qualificationAbbreviation = "B.Tech",
        resultType = ResultType.CGPA,
        result = "8.53 / 10"
    ),
    Education(
        institution = "Kathmandu Model College",
        academicLevel = AcademicLevel.HIGHER_SECONDARY,
        duration = "2018 – 2020",
        course = "Intermediate (Computer Science)",
        qualification = "",
        qualificationAbbreviation = "",
        resultType = ResultType.PERCENTAGE,
        result = "96.25%"
    )
)

/**
 * Professional journey milestones.
 * Tracks key career and educational achievements chronologically.
 */
val journeyMilestones = listOf(
    JourneyMilestone(
        year = "2018",
        title = "Started Computer Science",
        description = "Intermediate at Kathmandu Model College."
    ),
    JourneyMilestone(
        year = "2020",
        title = "A new chapter at NIT",
        description = "Completed Intermediate with 96.25%; began B.Tech in Dec 2020."
    ),
    JourneyMilestone(
        year = "2023",
        title = "Data Engineer Intern",
        description = "Digit Insurance · Jun–Jul 2023. FastAPI + PostgreSQL in practice."
    ),
    JourneyMilestone(
        year = "2024",
        title = "From campus to production",
        description = "Graduated with 8.53/10 CGPA; joined Lowe’s India in Jun 2024."
    ),
    JourneyMilestone(
        year = "AUG 2026",
        title = "Software Engineer",
        description = "Promoted from Associate Software Engineer at Lowe’s India."
    )
)