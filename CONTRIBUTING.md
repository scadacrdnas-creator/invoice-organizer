# Contributing to Invoice Organizer

Thank you for your interest in contributing! This document provides guidelines for contributing to the project.

## How to Contribute

### Reporting Bugs

Before creating bug reports, please check existing issues. When creating a bug report, include:

- A clear title and description
- Steps to reproduce the behavior
- Expected vs actual behavior
- Screenshots if applicable
- Android version and device information

### Suggesting Features

Feature suggestions are welcome! Please provide:

- A clear title and description
- The problem the feature would solve
- Examples of how the feature would be used

### Code Contributions

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/feature-name`
3. Make your changes
4. Run tests: `./gradlew test`
5. Commit your changes: `git commit -m "Add feature X"`
6. Push to the branch: `git push origin feature/feature-name`
7. Submit a pull request

## Development Guidelines

### Code Style

- Follow Kotlin coding conventions
- Use descriptive variable and function names
- Add KDoc comments for public APIs
- Keep functions small and focused

### Commit Messages

- Use present tense ("Add feature" not "Added feature")
- Use imperative mood ("Move cursor" not "Moves cursor")
- Limit subject line to 50 characters
- Reference issues when applicable

### Testing

- Write unit tests for ViewModels and use cases
- Write integration tests for database operations
- Aim for high test coverage

## Architecture Guidelines

### Adding a New Feature

1. **Domain Layer**: Define domain models and use cases
2. **Data Layer**: Add entities, DAOs, and repository methods
3. **Presentation Layer**: Create fragments and view models

### File Naming Conventions

- Fragments: `FeatureFragment.kt`
- ViewModels: `FeatureViewModel.kt`
- Entities: `FeatureEntity.kt`
- DAOs: `FeatureDao.kt`

## Questions?

Feel free to open an issue for any questions about contributing.
