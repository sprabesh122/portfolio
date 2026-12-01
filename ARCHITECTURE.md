# Application Architecture

## Overview

Portfolio is a single-module native Android application built
using Kotlin, Jetpack Compose and Material 3.

The application presents professional experience, education,
technical skills, achievements and personal projects through
a consistent, theme-aware user interface.

The architecture prioritizes simplicity, maintainability,
type safety and separation of responsibilities.

Since the application primarily displays static content,
additional architectural layers are intentionally avoided.

## Architecture Principles

- Single source of truth for navigation and theme state.
- Unidirectional data flow through state hoisting.
- Declarative and reusable Compose components.
- Type-safe navigation using Kotlin Serialization.
- Separation of static content from presentation.
- Shared visual design tokens.
- Dependencies and abstractions introduced only when justified.

## Technology Stack

| Technology | Purpose |
|------------|---------|
| Kotlin | Primary programming language |
| Jetpack Compose | Declarative UI |
| Material 3 | UI components and theming |
| Navigation Compose | Screen navigation and back stack management |
| Kotlin Serialization | Type-safe navigation destinations |
| SharedPreferences | Persistent theme preference |
| Android SDK | Application lifecycle and external intents |
| Gradle Kotlin DSL | Build configuration |
| Figma | Visual design reference |

## High-Level Architecture

```mermaid
flowchart TD
    A[MainActivity] --> B[PortfolioTheme]
    B --> C[PortfolioApp]
    C --> D[BottomNavigationBar]
    C --> E[PortfolioNavHost]
    D -->|Navigation events| E

    E --> F[HomeScreen]
    E --> G[EducationScreen]
    E --> H[ExperienceScreen]
    E --> I[ProjectsScreen]
    E --> J[AboutScreen]

    K[Static Portfolio Data] --> E
    L[Data Models] --> K

    M[SharedPreferences] <-->|Theme preference| A
    J -->|Theme selection| A
    J -->|Contact actions| N[Android Intents]
```

The application entry point manages appearance preferences,
while PortfolioApp manages the application shell and navigation.

Screen composables receive their required content and callbacks
without owning the NavController.

## Package Structure

```text
com.example.portfolio/
├── MainActivity.kt
├── PortfolioApp.kt
│
├── feature/
│   ├── data/
│   │   ├── About.kt
│   │   ├── EducationData.kt
│   │   ├── ExperienceData.kt
│   │   ├── HomeData.kt
│   │   └── RecognitionData.kt
│   │
│   ├── models/
│   │   ├── About.kt
│   │   ├── Education.kt
│   │   ├── JourneyMilestone.kt
│   │   ├── Profile.kt
│   │   ├── Recognition.kt
│   │   ├── TopBar.kt
│   │   ├── WorkExperience.kt
│   │   └── WorkHighlight.kt
│   │
│   ├── navigation/
│   │   ├── BottomNavItem.kt
│   │   ├── BottomNavItems.kt
│   │   ├── BottomNavigationBar.kt
│   │   ├── ContactActions.kt
│   │   ├── Destination.kt
│   │   ├── PortfolioNavHost.kt
│   │   └── TopLevelNavigation.kt
│   │
│   └── presentation/
│       ├── HomeScreen.kt
│       ├── EducationScreen.kt
│       ├── ExperienceScreen.kt
│       ├── ProjectsScreen.kt
│       ├── AboutScreen.kt
│       └── TopBarComposable.kt
│
└── ui/
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        ├── Type.kt
        ├── PortfolioScreenColors.kt
        └── PortfolioThemeMode.kt
```

## Package Responsibilities

### Application

MainActivity is responsible for:

- Initializing the application.
- Restoring the saved theme preference.
- Managing application-wide appearance state.
- Updating persistent theme preferences.
- Configuring edge-to-edge system bar appearance.

PortfolioApp is responsible for:

- Owning the NavController.
- Providing the application Scaffold.
- Rendering the shared bottom navigation.
- Observing the active navigation destination.
- Passing application-level state and callbacks to the NavHost.

### Data

The data package contains static portfolio content,
including academic information, professional experience,
recognition, skills and contact information.

Content is represented through Kotlin models and collections.

A repository is not required because the application
does not fetch, synchronize or cache remote portfolio data.

### Models

The models package defines structured portfolio information.

Data classes represent content, while enums represent
finite sets of supported values where appropriate.

Models remain independent of screen-specific rendering logic.

### Presentation

The presentation package contains Compose screens
and reusable UI components.

Screens receive data and callbacks through parameters.

Application-level state is managed outside individual screens,
allowing presentation components to focus on rendering
and forwarding user interactions.

Local UI state, such as scroll position, remains within Compose.

### Navigation

The navigation package contains:

- Type-safe destination definitions.
- Navigation graph configuration.
- Bottom navigation models and components.
- Shared top-level navigation behavior.
- External contact actions.

### Theme

The theme package provides:

- Material 3 theme configuration.
- Light and dark color palettes.
- Shared screen color definitions.
- Typography resources.
- Supported appearance preferences.

## Navigation Architecture

Navigation Compose manages five top-level destinations:

1. Home
2. Education
3. Experience
4. Projects
5. About

Home is the start destination.

```mermaid
flowchart TD
    A[PortfolioNavHost] --> H[Home]
    A --> E[Education]
    A --> X[Experience]
    A --> P[Projects]
    A --> B[About]

    H -->|Explore my work| X
    H -->|Education link| E
    H -->|Featured project| P
    H -->|Toolkit and contact links| B
    E -->|See the work that followed| X

    B -->|Email| M[Email application]
    B -->|Phone| D[Phone dialer]
    B -->|LinkedIn| L[Browser or LinkedIn]
```

The arrows between screens represent navigation actions,
not independent navigation graphs.

### Type-Safe Destinations

Destinations are represented by a sealed Kotlin interface
with serializable destination objects.

This avoids manually constructing string-based routes
and makes destination references type-safe.

### Top-Level Navigation

A shared NavHostController extension centralizes
top-level navigation behavior.

The implementation uses:

- `popUpTo` with the graph's start destination.
- `saveState` to retain destination state.
- `launchSingleTop` to avoid duplicate top entries.
- `restoreState` to restore previously saved state.
- An active-destination check to avoid unnecessary navigation.

The intended back behavior from a non-Home top-level
destination is to return to Home.

### Destination Selection

The selected bottom navigation item is derived from
the current navigation back stack entry.

There is no separate mutable selected-tab index.

This prevents the bottom navigation indicator from
becoming independent of the actual navigation destination.

### Navigation Callbacks

Screens expose callbacks for navigation actions rather
than receiving the NavController directly.

This reduces coupling between presentation components
and navigation infrastructure.

## State Management

The application uses Compose state and state hoisting.

The primary application-level mutable state is
the selected appearance preference.

Navigation state is owned by the NavController.

Static portfolio content does not require a separate
screen state container or ViewModel.

### State and Event Flow

```mermaid
flowchart TD
    A[User interaction] --> B[Composable callback]
    B --> C[State owner]
    C --> D[Updated state]
    D --> E[Compose recomposition]
    E --> F[Updated UI]
```

State flows down through composable parameters,
while user events flow up through callbacks.

This follows unidirectional data flow without introducing
unnecessary state-management abstractions.

## Theme Management

The application supports three appearance preferences:

- SYSTEM
- LIGHT
- DARK

The selected preference is distinct from the resolved
visual appearance.

When SYSTEM is selected, the application follows the
device's system theme.

LIGHT and DARK explicitly select their corresponding palettes.

### Theme Persistence

SharedPreferences stores the selected theme mode.

MainActivity restores the preference during application startup.

The preference is updated whenever the user changes the theme
through the shared top bar or About screen.

An invalid or unavailable preference falls back to the
configured default.

```mermaid
flowchart TD
    A[Application startup] --> B[Read SharedPreferences]
    B --> C[Resolve theme preference]
    C --> D[Apply PortfolioTheme]
    D --> E[Render application]
    E --> F[User changes theme]
    F --> G[Update Compose state]
    G --> H[Persist preference]
    G --> D
```

Theme preferences survive normal application restarts.

Clearing application data or uninstalling the application
normally removes its local preferences.

## Design System

The visual implementation is based on the project's
Figma design, with intentional adjustments during development.

Shared design elements include:

- Light and dark color palettes.
- Inter typography.
- Roboto Mono supporting labels.
- Consistent card shapes and borders.
- Reusable top bar.
- Custom floating bottom navigation.
- Reusable project showcase.
- Theme-aware icons and visual accents.

Compose previews support visual development and inspection
of screens and individual UI components.

## External Android Integration

The About screen provides contact actions through
implicit Android intents.

- Email opens a compatible email application.
- Phone opens the system dialer.
- LinkedIn opens a compatible browser or application.

Contact actions are handled outside individual contact-row
composables.

Unavailable intent handlers are handled gracefully.

## Architecture Trade-offs

The application intentionally does not introduce:

- ViewModel and StateFlow-based screen architecture.
- Repository or domain/use-case layers.
- Room database.
- Retrofit networking.
- Hilt dependency injection.
- Multi-module architecture.
- Background synchronization.

These technologies are valuable when their corresponding
requirements exist.

For a predominantly static portfolio application,
introducing them would increase complexity without
providing proportional benefits.

## Validation

The application includes Compose previews for visual inspection.

Functional validation focuses on:

- Navigation between all five destinations.
- Bottom navigation selection.
- Back stack behavior.
- Destination and scroll-state restoration.
- Light, Dark and System appearance preferences.
- Theme persistence across application restarts.
- External contact actions.
- Content scrolling and layout consistency.

This document does not claim comprehensive automated
test coverage or production certification.

## Scope

Portfolio is a personal Android project designed to
demonstrate practical Android development skills.

The application does not require a backend, authentication,
remote data synchronization or Play Store distribution.