# Live Football World Cup Scoreboard

A simple Java library that manages live football match scores. Implemented for a coding challenge.

## Features

- **Start Match**: Add a new match with initial score 0-0
- **Update Score**: Update the score for the most recently started match
- **Finish Match**: Remove a match from the scoreboard
- **Get Summary**: Get all matches sorted by total score (highest first), with ties broken by start order (most recent first)

## Usage

```java
LiveFootballScoreBoard scoreBoard = new LiveFootballScoreBoard();

// Start a match
Match match = scoreBoard.startMatch("Mexico", "Canada");

// Update score (updates the most recent match)
scoreBoard.updateScore(0, 5);

// Finish match
scoreBoard.finishMatch(match);

// Get sorted summary
List<Match> summary = scoreBoard.getLiveMatchesSorted();
```

## Design Decisions

### Sorting Approach

The sorting uses a **sequence number** (`startOrder`) instead of timestamps:

1. **Primary**: Total score (descending) - highest scoring matches first
2. **Secondary**: `startOrder` (descending) - most recently started matches first

**Why sequence number over timestamps?**
- **Deterministic**: Timestamps depend on millisecond precision which may be identical for matches created in quick succession
- **Reliable**: Sequence numbers guarantee correct ordering regardless of when matches were created
- **Simple**: No dependency on system time or clock resolution

## Building and Testing

```bash
# Compile
mvn compile

# Run tests
mvn test

# Package
mvn package
```

## Validation

The library includes input validation:
- Cannot start a match with the same team playing itself
- Cannot start duplicate matches (same home/away teams)
- Cannot update score with negative values
- Cannot update score when no matches exist
- Cannot finish a match that isn't on the scoreboard

## Technologies

- Java 21
- JUnit 5 for testing
- Lombok for reducing boilerplate
- Maven for build management
