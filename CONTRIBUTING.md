# Contributing to Java Tree Implementations

Thank you for your interest in contributing to this project! This document provides guidelines and steps for contributing.

## Getting Started

1. Fork the repository
2. Clone your fork:
```bash
git clone https://github.com/YOUR_USERNAME/java-tree-implementations.git
cd java-tree-implementations
```

3. Create a new branch for your feature:
```bash
git checkout -b feature/your-feature-name
```

## Development Guidelines

### Code Style
- Use consistent indentation (4 spaces)
- Follow Java naming conventions:
  - Classes: PascalCase (e.g., `AVLTree`)
  - Methods and variables: camelCase (e.g., `insertNode`)
  - Constants: UPPER_SNAKE_CASE (e.g., `MAX_DEPTH`)
- Add comments for complex algorithms
- Include JavaDoc for public methods

### Testing
- Write tests for new features
- Ensure all existing tests pass
- Test edge cases
- Include performance benchmarks for significant changes

### Commit Guidelines
- Use clear, descriptive commit messages
- Start with a verb in present tense (e.g., "Add", "Fix", "Update")
- Reference issues in commits where applicable
- Keep commits focused and atomic

Example commit messages:
```
Add delete operation to AVL Tree
Fix balance factor calculation in Red-Black Tree
Update B+ Tree range query performance
```

## Adding New Features

### Adding a New Tree Implementation
1. Create implementation file (e.g., `NewTree.java`)
2. Create test file (e.g., `TestNewTree.java`)
3. Add documentation in README.md
4. Add performance benchmarks
5. Update comparison table

### Modifying Existing Implementations
1. Document the reason for modification
2. Ensure backwards compatibility
3. Update tests
4. Update documentation

## Pull Request Process

1. Update documentation reflecting changes
2. Add or update tests
3. Ensure code builds and tests pass
4. Update README.md if needed
5. Create pull request with:
   - Clear title and description
   - Reference to related issues
   - List of changes made
   - Any breaking changes

## Running Tests
```bash
# Compile all files
javac *.java

# Run specific test
java TestAVL
java TestRB
java TestBTree
java TestBPlusTree
```

## Areas for Contribution

1. High Priority
   - Implement delete operations
   - Add JUnit test suite
   - Improve error handling
   - Add performance benchmarks

2. Medium Priority
   - Add visualization tools
   - Implement iterator pattern
   - Add serialization support
   - Create usage examples

3. Low Priority
   - Add more tree variants
   - Create GUI demos
   - Add documentation in other languages

## Questions or Problems?

- Open an issue for bugs
- Use discussions for questions
- Tag maintainers for urgent issues

Thank you for contributing!