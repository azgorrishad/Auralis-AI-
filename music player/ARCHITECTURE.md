# Architecture

This project strictly adheres to Clean Modular Architecture principles, ensuring scalability, testability, and clear separation of concerns.

## Module Map
- `:app` - DI application root. Connects modules via Hilt. No business logic.
- `:core` - Base classes, Result wrappers, ErrorManager, FeatureManager, Extensions.
- `:ai` - Recommendation Engine abstractions (`RecommendationProvider`), ContextEngine, MemoryEngine, OptimizationController.
- `:audio` - Media3 PlaybackService, PlayerController, AudioFocusManager, EqualizerManager.
- `:data` - Room Database, DataStore preferences, MediaStore integration, Repositories.
- `:domain` - Use Cases, Domain Models, Repository Interfaces.
- `:ui` - Jetpack Compose screens, ViewModels, Navigation, Theme, and Developer Dashboard.
- `:monitoring` - Instrumentation, Profiler, and Metrics Dashboard.
- `:workers` - BackgroundTaskManager and all WorkManager classes.

## Dependency Injection
Hilt is used throughout the project. Scopes are strictly enforced to prevent memory leaks.

## AI Layer
The AI engine is abstracted behind `RecommendationProvider`. MVP utilizes `MetadataRecommendationProvider`, with `VectorRecommendationProvider` planned for future ML integrations.

## Feature Flags
In-development features are protected by `FeatureManager` (found in the `:core` module).
