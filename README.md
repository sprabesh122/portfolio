# Portfolio — Android Application

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material_3-087550?style=for-the-badge)
![Figma](https://img.shields.io/badge/Figma-F24E1E?style=for-the-badge&logo=figma&logoColor=white)

> Thoughtful UI. Resilient systems.

A native Android portfolio application built with Kotlin and
Jetpack Compose, showcasing my professional experience, education,
technical expertise, achievements and personal projects.

The project focuses on type-safe navigation, predictable back stack
management, persistent appearance preferences and reusable UI
components, while keeping the architecture proportional to the
application's requirements.

---

## Screenshots

### Light Theme

<table>
  <tr>
    <th>Home</th>
    <th>Education</th>
    <th>Experience</th>
    <th>Projects</th>
    <th>About</th>
  </tr>
  <tr>
    <td><img src="screenshots/light/light-home.png" width="180" alt="Home Light"/></td>
    <td><img src="screenshots/light/light-education.png" width="180" alt="Education Light"/></td>
    <td><img src="screenshots/light/light-experience.png" width="180" alt="Experience Light"/></td>
    <td><img src="screenshots/light/light-projects.png" width="180" alt="Projects Light"/></td>
    <td><img src="screenshots/light/light-about.png" width="180" alt="About Light"/></td>
  </tr>
</table>

### Dark Theme

<table>
  <tr>
    <th>Home</th>
    <th>Education</th>
    <th>Experience</th>
    <th>Projects</th>
    <th>About</th>
  </tr>
  <tr>
    <td><img src="screenshots/dark/dark-home.png" width="180" alt="Home Dark"/></td>
    <td><img src="screenshots/dark/dark-education.png" width="180" alt="Education Dark"/></td>
    <td><img src="screenshots/dark/dark-experience.png" width="180" alt="Experience Dark"/></td>
    <td><img src="screenshots/dark/dark-projects.png" width="180" alt="Projects Dark"/></td>
    <td><img src="screenshots/dark/dark-about.png" width="180" alt="About Dark"/></td>
  </tr>
</table>

---

## Features

### Application Screens

| Screen | Description |
|--------|-------------|
| Home | Professional introduction, business impact, recognition and featured project |
| Education | Academic qualifications, achievements and chronological learning journey |
| Experience | Professional experience, feature ownership and business contributions |
| Projects | Personal project showcase and engineering highlights |
| About | Technical skills, engineering principles, contact actions and appearance settings |

### Core Capabilities

- Five interconnected top-level navigation destinations.
- Custom floating bottom navigation bar.
- Type-safe navigation using Kotlin Serialization.
- Centralized back stack management.
- Destination state saving and restoration.
- Light, Dark and System appearance preferences.
- Persistent theme selection across application launches.
- Native Android contact actions using implicit intents.
- Custom adaptive launcher icon.
- Edge-to-edge application layout.
- Reusable Compose components and custom typography.
- Light and dark Compose previews.

---

## Technology Stack

| Technology | Implementation |
|------------|----------------|
| Kotlin | Primary programming language |
| Jetpack Compose | Declarative UI development |
| Material 3 | UI components and theming |
| Navigation Compose | Navigation and back stack management |
| Kotlin Serialization | Type-safe destination definitions |
| SharedPreferences | Local theme preference persistence |
| Android SDK | Lifecycle, system bars and implicit intents |
| Gradle Kotlin DSL | Build configuration |
| Version Catalog | Dependency management |
| Figma | UI design reference |

---

## Navigation Architecture

Navigation is the primary technical focus of this project.

The application uses a single NavController and a centralized
navigation graph to manage five top-level destinations.

```mermaid
flowchart TD
    A[PortfolioApp] --> B[NavController]
    A --> C[BottomNavigationBar]
    C -->|Navigation events| B
    B --> D[PortfolioNavHost]

    D --> H[Home]
    D --> E[Education]
    D --> X[Experience]
    D --> P[Projects]
    D --> S[About]

    H -->|Explore my work| X
    H -->|Education link| E
    H -->|Featured project| P
    H -->|Toolkit and contact| S
    E -->|Experience link| X
```

### Type-Safe Destinations

Navigation destinations are represented by serializable
Kotlin objects instead of manually constructed string routes.

```kotlin
sealed interface Destination {

    @Serializable
    data object Home : Destination

    @Serializable
    data object Education : Destination

    @Serializable
    data object Experience : Destination

    @Serializable
    data object Projects : Destination

    @Serializable
    data object About : Destination
}
```

### Back Stack Management

Top-level navigation behavior is centralized through
a NavHostController extension function.

The navigation strategy uses:

- `popUpTo` to manage the top-level back stack.
- `launchSingleTop` to avoid duplicate destination entries.
- `saveState` to preserve destination state.
- `restoreState` to restore previously saved state.
- Active destination checks to avoid redundant navigation.

The selected bottom navigation item is derived from the
current back stack entry rather than maintaining an
independent selected-tab state.

### Navigation Callbacks

Screen composables expose navigation callbacks instead
of directly depending on NavController.

This reduces coupling, improves component reusability
and simplifies Compose previews.

---

## State Management

The application uses Compose state and state hoisting
with unidirectional data flow.

```mermaid
flowchart LR
    A[User Interaction] --> B[UI Callback]
    B --> C[State Owner]
    C --> D[Updated State]
    D --> E[Compose UI]
```

Navigation state is owned by NavController, while the
application-wide appearance preference is managed by
MainActivity.

Static portfolio content is represented using Kotlin
data classes and collections.

A separate ViewModel or reactive state container is
not required for the current application scope.

---

## Theme Management

The application supports three appearance preferences:

| Mode | Behavior |
|------|----------|
| System | Follows the device appearance |
| Light | Explicitly applies the light theme |
| Dark | Explicitly applies the dark theme |

Theme preferences are persisted using SharedPreferences
and restored during application startup.

The shared top bar and About screen update the same
application-level theme preference.

Status bar and navigation bar icon appearances are
updated according to the resolved application theme.

### Design System

- Shared light and dark color palettes.
- Inter typography.
- Roboto Mono supporting labels.
- Consistent shapes, spacing and visual hierarchy.
- Reusable cards, technology tags and navigation components.
- Custom PS monogram and adaptive launcher icon.

---

## Project Structure

```text
portfolio/
├── app/
│   └── src/main/
│       ├── java/com/example/portfolio/
│       │   ├── MainActivity.kt
│       │   ├── PortfolioApp.kt
│       │   │
│       │   ├── feature/
│       │   │   ├── data/
│       │   │   ├── models/
│       │   │   ├── navigation/
│       │   │   └── presentation/
│       │   │
│       │   └── ui/
│       │       └── theme/
│       │
│       └── res/
│           ├── drawable/
│           ├── font/
│           ├── mipmap-anydpi-v26/
│           └── values/
│
├── gradle/
├── screenshots/
│   ├── light/
│   └── dark/
├── ARCHITECTURE.md
├── TECHNICAL_DECISIONS.md
└── README.md
```

### Package Responsibilities

| Package | Responsibility |
|---------|----------------|
| `feature/data` | Static portfolio content |
| `feature/models` | Structured data models |
| `feature/navigation` | Destination definitions, navigation graph and contact actions |
| `feature/presentation` | Compose screens and reusable UI components |
| `ui/theme` | Colors, typography and appearance configuration |

---

## Engineering Decisions

The application follows a lightweight, single-module
Compose architecture.

Technologies are introduced based on actual application
requirements rather than architectural complexity alone.

The application intentionally does not require:

- Backend services or authentication.
- Room database.
- Retrofit networking.
- Hilt dependency injection.
- Repository and domain layers.
- ViewModel-based screen architecture.

For a predominantly static portfolio application,
these abstractions would introduce unnecessary complexity.

Detailed documentation:

- [Application Architecture](ARCHITECTURE.md)
- [Technical Decisions and Trade-offs](TECHNICAL_DECISIONS.md)

---

## Getting Started

### Prerequisites

- Android Studio compatible with the project's Gradle configuration.
- Android SDK as specified in the application build configuration.
- Android emulator or compatible physical Android device.

### Clone the Repository

```bash
git clone https://github.com/sprabesh122/portfolio.git
cd portfolio
```

### Run the Application

1. Open the project in Android Studio.
2. Allow Gradle synchronization to complete.
3. Select an emulator or physical Android device.
4. Run the `app` configuration.

### Build from Terminal

```bash
./gradlew assembleDebug
```

The generated debug APK is available under:

```text
app/build/outputs/apk/debug/
```

---

## Key Engineering Learnings

This project provided practical experience with:

- Type-safe Navigation Compose APIs.
- Navigation graph and back stack management.
- Destination state restoration.
- Deriving UI selection from navigation state.
- State hoisting and callback-based communication.
- Declarative and reusable Compose layouts.
- Application-wide theme management.
- Local preference persistence.
- Native Android intent integration.
- Figma-to-Compose implementation.
- Pragmatic architectural decision-making.

---

## Project Status

Completed personal portfolio project.

The application is intended as a demonstration of
native Android development and does not require
Play Store distribution.

---

## Acknowledgements

- [Inter](https://github.com/rsms/inter) — Application typography.
- [Roboto Mono](https://github.com/googlefonts/RobotoMono) — Supporting typography.
- [Lucide](https://lucide.dev/) — Interface iconography.

See [Third-Party Notices](THIRD_PARTY_NOTICES.md)
for applicable asset licenses and acknowledgements.

---

## Author

**Prabesh Kumar Sah**

Software Engineer — Android

- [GitHub](https://github.com/sprabesh122)
- [LinkedIn](https://www.linkedin.com/in/sprabesh122/)

---

<p align="center">
    Kotlin at the core. People at the center.
</p>