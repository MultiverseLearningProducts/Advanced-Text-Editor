# Unit 1 Workshop: Playlist Manager with Linked Lists

## Overview
This Skillable lab activity requires you to implement a music playlist manager that uses linked lists to manage songs, navigate through playlists, and support advanced features like shuffle and repeat modes. This activity builds on the linked list concepts you learned in the async unit's text editor solution.

## Learning Objectives
- Implement a doubly linked list for playlist navigation (building on text editor patterns)
- Create circular connections for repeat functionality (extending undo/redo concepts)
- Apply advanced linked list operations (shuffle, merge, cycle detection)
- Adapt linked list patterns from one use case to another

## Context
You're building a music playlist manager that needs to support:
- Song navigation (forward/backward through songs)
- Repeat functionality (NONE, ONE, ALL modes)
- Advanced operations (shuffle, merge, cycle detection)
- Multiple playlist management

The system requires:
- A doubly linked list for songs with bidirectional navigation (similar to text editor's text lines)
- Circular connections for repeat ALL mode (similar to text editor's circular history)
- Optimization for performance
- Handling of complex edge cases

## Project Structure
```
src/main/java/com/jse/playlist/
├── Song.java              # Song data class
├── SongNode.java          # Node class for doubly linked list (similar to TextLineNode)
├── RepeatMode.java        # Enum for repeat modes
├── Playlist.java          # Main playlist class (similar to TextEditor)
└── PlaylistManager.java  # Manages multiple playlists

src/test/java/com/jse/playlist/
├── PlaylistTest.java           # Test cases for Playlist
└── PlaylistManagerTest.java    # Test cases for PlaylistManager
```

## Requirements

### 1. Song and SongNode Classes
- `Song` - Represents a song with title, artist, and duration
- `SongNode` - Node class with song data, next, and previous references (similar to TextLineNode)

### 2. Playlist Class
- Use doubly linked list to store songs (similar to text editor's text lines)
- Maintain head, tail, and current song pointer (similar to cursor)
- Implement the following methods:
  - `addSong(Song song)` - Add song to end of playlist
  - `addSongAt(Song song, int index)` - Add song at specific position
  - `removeSong(String title)` - Remove song by title
  - `removeCurrentSong()` - Remove current song
  - `nextSong()` - Move to next song (handles repeat modes)
  - `previousSong()` - Move to previous song
  - `getCurrentSong()` - Get current song
  - `getAllSongs()` - Get all songs as a list
  - `getSongCount()` - Get total number of songs (O(1) using size tracking)
  - `getTotalDuration()` - Get total duration of all songs

### 3. Repeat Functionality (Circular Linked Lists)
- Implement circular connections for repeat ALL mode (similar to circular history)
- Handle three repeat modes:
  - `NONE` - Play once, stop at end
  - `ONE` - Repeat current song
  - `ALL` - Repeat entire playlist (circular)
- Implement:
  - `setRepeatMode(RepeatMode mode)` - Set repeat mode
  - `updateCircularConnections()` - Update circular connections based on mode

### 4. Advanced Operations
- `shuffle()` - Randomly reorder songs
- `mergePlaylist(Playlist other)` - Merge another playlist into this one
- `hasCycle()` - Detect cycles using Floyd's algorithm
- `findSong(String title)` - Find song by title

### 5. PlaylistManager Class
- Manage multiple playlists
- Implement:
  - `createPlaylist(String name)` - Create new playlist
  - `getPlaylist(String name)` - Get playlist by name
  - `deletePlaylist(String name)` - Delete playlist
  - `setCurrentPlaylist(String name)` - Set active playlist
  - `getAllPlaylistNames()` - Get all playlist names
  - `renamePlaylist(String oldName, String newName)` - Rename playlist

### 6. Edge Cases to Handle
- Empty playlist
- Single song playlist
- Current song at boundaries (beginning/end)
- Repeat mode transitions
- Null references

## Implementation Steps

1. **Design the data structures** - Plan SongNode and Playlist classes (reference text editor solution)
2. **Implement doubly linked list** - Create SongNode and basic Playlist structure
3. **Implement song navigation** - Add bidirectional traversal methods (similar to cursor movement)
4. **Implement circular connections** - Create circular links for repeat ALL mode (similar to circular history)
5. **Implement repeat modes** - Add NONE, ONE, ALL mode handling
6. **Add advanced operations** - Implement shuffle, merge, cycle detection
7. **Implement PlaylistManager** - Create multi-playlist management
8. **Handle edge cases** - Test and fix boundary conditions
9. **Test and debug** - Run test cases and optimize performance

## Building on the Text Editor Solution

This activity builds on the text editor solution from the async unit. Key pattern adaptations:
- **TextLineNode → SongNode**: Similar node structure with data, next, previous
- **TextEditor → Playlist**: Similar doubly linked list structure
- **Cursor movement → Song navigation**: Similar bidirectional traversal
- **Circular history → Repeat functionality**: Similar circular list concepts

Reference the `solution` branch to see how these patterns were implemented in the text editor.

## Testing
Run the provided test cases:
```bash
mvn test
```

## Resources
- Starter code framework provided (this branch)
- Solution branch for reference (text editor implementation)
- Test cases for validation
- Performance benchmarks included

## Branches
- `main` - Starter code for async unit (Text Editor)
- `solution` - Complete solution for async unit (Text Editor)
- `workshop` - Starter code for workshop (Playlist Manager) - **You are here**
- `workshop-solution` - Complete solution for workshop (Playlist Manager)
