# Unit 1 Workshop: Playlist Manager with Linked Lists

## Overview
This workshop activity builds on your linked list knowledge from the async unit. You'll implement a playlist manager that uses linked lists to manage songs, navigate through playlists, and support advanced features like shuffle and repeat modes.

## Learning Objectives
- Extend linked list implementations for a different real-world application
- Apply doubly linked lists for bidirectional playlist navigation
- Implement circular linked lists for repeat functionality
- Apply advanced linked list operations (merging, cycle detection)
- Optimize playlist operations for performance

## Context
You're building a music playlist manager that needs to support:
- Adding and removing songs from playlists
- Navigating forward and backward through songs
- Shuffle mode (random order)
- Repeat modes (repeat one, repeat all)
- Playlist merging and management
- Efficient song lookup and navigation

The system requires:
- Doubly linked lists for song navigation (forward/backward)
- Circular linked lists for repeat functionality
- Advanced operations for playlist management

## Project Structure
```
src/main/java/com/jse/playlist/
├── Song.java                  # Song data class
├── SongNode.java              # Node for doubly linked list
├── Playlist.java              # Main playlist manager class
└── PlaylistManager.java       # Manager for multiple playlists

src/test/java/com/jse/playlist/
└── PlaylistTest.java          # Test cases
```

## Requirements

### 1. Song and SongNode Classes
- Create Song class with: title, artist, duration
- Create SongNode class with song data and next/previous references
- Support for song metadata

### 2. Playlist Class (Doubly Linked List)
- Use doubly linked list to store songs
- Maintain current song pointer (like cursor in text editor)
- Implement navigation: nextSong(), previousSong(), playCurrent()
- Support adding/removing songs at different positions
- Track playlist size efficiently

### 3. Circular List for Repeat Functionality
- Implement repeat modes: NONE, ONE, ALL
- Use circular connections for repeat all mode
- Handle repeat one mode (stay on same song)

### 4. Advanced Operations
- Shuffle playlist (reorder songs randomly)
- Merge two playlists
- Detect cycles in playlist (for debugging)
- Find song by title/artist
- Get playlist statistics (total duration, song count)

### 5. PlaylistManager Class
- Manage multiple playlists
- Switch between playlists
- Create, delete, and rename playlists
- Export/import playlist functionality

## Implementation Steps

1. **Design the data structures** - Plan Song, SongNode, and Playlist classes
2. **Implement doubly linked list** - Create Playlist with navigation
3. **Implement circular repeat** - Add repeat functionality
4. **Add advanced operations** - Shuffle, merge, cycle detection
5. **Create PlaylistManager** - Manage multiple playlists
6. **Test thoroughly** - Run test cases and handle edge cases

## Building on Async Unit Solution

This workshop activity builds on the linked list concepts from the async unit's text editor:
- **Similar structure**: Doubly linked list for navigation (like text editor's cursor)
- **Extended concepts**: Circular lists for repeat (like text editor's history)
- **New applications**: Different use case (playlist vs text editor)
- **Advanced operations**: Cycle detection, merging, shuffling

You can reference the solution branch for linked list implementation patterns, but adapt them for playlist management.

## Testing
Run the provided test cases:
```bash
mvn test
```

## Resources
- Starter code framework provided
- Test cases for validation
- Solution branch for reference (text editor implementation)
