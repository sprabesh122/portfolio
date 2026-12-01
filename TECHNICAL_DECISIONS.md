# Technical Decisions

## Overview

This document records the engineering decisions behind
the implemented Portfolio application.

Decisions are based on the actual requirements of the project
rather than the adoption of technologies for demonstration alone.

---

## Decision 1: Kotlin and Jetpack Compose

### Decision

Build the application using Kotlin and Jetpack Compose.

### Alternatives

- XML-based Android Views.
- Fragment-based UI architecture.
- Cross-platform UI frameworks.

### Rationale

- Declarative UI development.
- Natural integration with Kotlin.
- Composable and reusable UI components.
- Convenient state-driven rendering.
- Compose previews for visual development.

### Trade-offs

Compose requires an understanding of state management,
recomposition and layout behavior.

---

## Decision 2: Single-Module Application

### Decision

Maintain a single Android application module.

### Alternatives

- Feature-based Gradle modules.
- Separate core and feature modules.
- Multi-layer modular architecture.

### Rationale

- Small and clearly defined application scope.
- Limited dependency complexity.
- Simpler build configuration.
- Easier project navigation and maintenance.

### Trade-offs

Multi-module isolation may become valuable if the
application grows substantially.

For the current scope, a single module is sufficient.

---

## Decision 3: Type-Safe Navigation Compose

### Decision

Represent navigation destinations using a sealed
Kotlin interface and serializable destination objects.

### Alternatives

- String-based navigation routes.
- Manually constructed route arguments.
- Fragment-based navigation.

### Rationale

- Type-safe destination references.
- Reduced reliance on string constants.
- Centralized destination definitions.
- Clear navigation graph structure.
- Integration with Kotlin Serialization.

### Trade-offs

Requires serialization support and familiarity with
type-safe navigation APIs.

The additional configuration is justified by improved
navigation correctness and maintainability.

---

## Decision 4: Centralized Top-Level Navigation

### Decision

Centralize primary destination navigation through
a shared NavHostController extension.

### Alternatives

- Implement navigation options independently in every screen.
- Navigate directly without back stack configuration.
- Create separate navigation controllers for each screen.

### Rationale

A shared navigation function ensures consistent
behavior across bottom navigation and screen-level links.

The implementation uses:

- Active-destination checks.
- `popUpTo`
- `saveState`
- `launchSingleTop`
- `restoreState`

### Trade-offs

Requires careful definition of the intended back stack behavior.

Centralization reduces duplicated navigation logic
and makes the behavior easier to reason about.

---

## Decision 5: Derive Bottom Navigation Selection

### Decision

Derive the selected bottom navigation destination
from the current NavController back stack entry.

### Alternatives

- Maintain a separate selected-tab index.
- Store selection independently in each screen.
- Manually synchronize selection after every navigation action.

### Rationale

The NavController already owns the active destination.

Deriving selection from navigation state prevents
independent UI state from becoming inconsistent
with the actual displayed screen.

### Trade-offs

The application must correctly match navigation
destinations against the configured bottom navigation items.

---

## Decision 6: Navigation Through Callbacks

### Decision

Expose navigation callbacks from screen composables
instead of passing NavController directly.

### Alternatives

- Pass NavController into every screen.
- Create a separate controller for each screen.
- Embed destination navigation throughout UI components.

### Rationale

- Reduces coupling between UI and navigation.
- Keeps composables focused on presentation.
- Improves component reuse.
- Simplifies Compose previews.
- Centralizes navigation responsibilities.

### Trade-offs

Callbacks require explicit parameter wiring between
the navigation graph and destination composables.

---

## Decision 7: Compose State and State Hoisting

### Decision

Manage the selected appearance preference at the
application level using Compose state.

### Alternatives

- ViewModel with StateFlow.
- Independent theme state in every screen.
- Global mutable singleton state.

### Rationale

The application has limited mutable state.

Theme selection is shared across destinations,
while navigation state is managed by NavController.

State hoisting provides a single source of truth
without additional screen-state abstractions.

### Trade-offs

A dedicated ViewModel could become appropriate if
application-level logic or asynchronous state grows.

It is not required for the current implementation.

---

## Decision 8: SharedPreferences for Theme Persistence

### Decision

Persist the selected appearance mode using SharedPreferences.

### Alternatives

- In-memory Compose state only.
- Preferences DataStore.
- Room database.

### Rationale

The application stores one small enum-based preference.

SharedPreferences satisfies the persistence requirement
without introducing additional dependencies or reactive
data-stream management.

### Trade-offs

SharedPreferences does not provide the transactional
and reactive capabilities of DataStore.

DataStore would be a suitable alternative for a larger
or more complex preference-management system.

For the current requirement, SharedPreferences is sufficient.

---

## Decision 9: Static Data Without Repository Layers

### Decision

Represent portfolio content through Kotlin data classes
and static collections.

### Alternatives

- Repository abstraction.
- Remote API.
- Local database.
- Domain and use-case layers.

### Rationale

Portfolio content is known at build time.

There is no requirement for:

- Remote fetching.
- Local database queries.
- Synchronization.
- Complex data transformation.
- Offline caching.

A repository would introduce indirection without
solving an existing application problem.

### Trade-offs

Updating portfolio content requires modifying the
application source and rebuilding it.

This is acceptable for a personal portfolio project.

---

## Decision 10: Shared Theme and Visual Design Tokens

### Decision

Use shared color definitions and typography resources
across all five screens.

### Alternatives

- Independent colors inside each screen.
- Unmodified default Material 3 styling.
- A separate design-system module.

### Rationale

- Consistent visual appearance.
- Support for light and dark themes.
- Reduced duplication of color values.
- Easier maintenance of application-wide styling.
- Alignment with the Figma design.

### Trade-offs

Some screen-specific presentation helpers remain local.

Components should be generalized when meaningful
reuse is established rather than through premature abstraction.

---

## Decision 11: Reusable Compose Components

### Decision

Extract reusable components where common UI behavior
or repeated presentation warrants it.

### Examples

- Top bar.
- Bottom navigation.
- Project showcase card.
- Card containers.
- Technology tags.
- Section headings.
- Theme-aware UI elements.

### Rationale

- Consistent presentation.
- Improved readability.
- Reduced duplication where practical.
- Smaller and more focused composable responsibilities.

### Trade-offs

Over-generalized components can introduce unnecessary
parameters and make simple layouts harder to understand.

Component abstraction is guided by actual usage.

---

## Decision 12: Native Android Contact Integration

### Decision

Use implicit Android intents to support email,
phone and LinkedIn contact actions.

### Alternatives

- Implement in-app email functionality.
- Embed a WebView.
- Integrate external service SDKs.

### Rationale

- Reuses existing Android applications.
- Avoids unnecessary dependencies.
- Does not require direct calling permissions.
- Keeps contact behavior aligned with platform conventions.

### Trade-offs

The available action handlers depend on the applications
installed on the device.

Unavailable handlers must be handled gracefully.

---

## Decision 13: Edge-to-Edge System Bar Integration

### Decision

Use edge-to-edge rendering with system bar appearance
derived from the active application theme.

### Rationale

- Consistent modern Android presentation.
- Readable status and navigation bar indicators.
- Correct icon appearance in both visual themes.

### Trade-offs

Edge-to-edge layouts require appropriate handling of
system insets and content clearance.

---

## Decision 14: Figma-Based UI Development

### Decision

Use the approved Figma design as the primary visual reference.

### Rationale

- Clear visual direction.
- Consistent spacing and typography.
- Defined component appearance.
- Improved design-to-development workflow.

### Trade-offs

Some design adjustments were made during implementation
to reflect the actual application scope.

The Portfolio application replaces the originally proposed
expense-tracker showcase.

Only implemented projects and capabilities are presented
as completed work.

---

## Decision 15: Keep the Scope Appropriate

### Decision

Complete the application as a personal portfolio project
without unnecessary production infrastructure.

### Technologies Not Introduced

- Hilt.
- Room.
- Retrofit.
- ViewModel-based screen architecture.
- StateFlow-based application state.
- Clean Architecture domain and use-case layers.
- Multi-module architecture.
- Background synchronization.

### Rationale

The application is primarily static and has
minimal business logic.

Each technology should be selected because it solves
a concrete engineering problem.

Adding unnecessary architecture solely to increase the
number of technologies listed would reduce maintainability.

### Trade-offs

Additional infrastructure may become appropriate if
the application's requirements change.

---

## Engineering Summary

The project demonstrates:

- Type-safe Android navigation.
- Centralized back stack management.
- Destination state restoration.
- Declarative Compose UI development.
- State hoisting and unidirectional data flow.
- Persistent appearance preferences.
- Reusable and theme-aware UI components.
- Native Android intent integration.
- Pragmatic architectural decision-making.

The goal is not maximum architectural complexity.

The goal is an implementation whose complexity
is proportional to its requirements.