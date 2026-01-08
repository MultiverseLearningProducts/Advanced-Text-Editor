package com.jse.playlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Playlist implementation using doubly linked lists for song navigation
 * and circular linked lists for repeat functionality.
 * 
 * This builds on the linked list concepts from the text editor solution:
 * - Doubly linked list structure (similar to TextLineNode/TextEditor)
 * - Current pointer navigation (similar to cursor)
 * - Circular connections for repeat functionality
 * 
 * TODO: Implement all methods to build a fully functional playlist manager.
 * Reference the solution branch for the text editor to see similar patterns.
 */
public class Playlist {
    private String name;
    private SongNode head;
    private SongNode tail;
    private SongNode current; // Current song being played
    private int songCount; // Optimization: track size for O(1) operations
    private RepeatMode repeatMode;
    private boolean shuffled;
    
    /**
     * Constructs a new empty Playlist.
     * 
     * @param name The name of the playlist
     */
    public Playlist(String name) {
        // TODO: Initialize all fields
        this.name = name;
        // TODO: Set up initial state for empty playlist
    }
    
    /**
     * Adds a song to the end of the playlist.
     * 
     * @param song The song to add
     */
    public void addSong(Song song) {
        // TODO: Create a new SongNode with the song
        // TODO: Handle empty playlist case (set head, tail, current)
        // TODO: Handle non-empty playlist (add to end, update tail)
        // TODO: Update songCount
        // TODO: Update circular connections if needed
    }
    
    /**
     * Adds a song at a specific position (0-based index).
     * 
     * @param song The song to add
     * @param index The position to insert at
     */
    public void addSongAt(Song song, int index) {
        // TODO: Validate index bounds
        // TODO: Handle edge cases (empty list, add at end, add at beginning)
        // TODO: Insert in middle if needed
        // TODO: Update songCount
        // TODO: Update circular connections
    }
    
    /**
     * Removes the current song from the playlist.
     * Moves to next song if available, otherwise previous song.
     */
    public void removeCurrentSong() {
        // TODO: Handle empty playlist case
        // TODO: Handle single song case
        // TODO: Handle removing head
        // TODO: Handle removing tail
        // TODO: Handle removing from middle
        // TODO: Update songCount
        // TODO: Update circular connections
    }
    
    /**
     * Removes a song by title.
     * 
     * @param title The title of the song to remove
     * @return true if song was found and removed, false otherwise
     */
    public boolean removeSong(String title) {
        // TODO: Find the song node with matching title
        // TODO: If found, remove it (you can use removeCurrentSong logic)
        // TODO: Return true if removed, false if not found
        return false;
    }
    
    /**
     * Moves to the next song in the playlist.
     * Handles repeat modes appropriately.
     * 
     * @return true if moved to next song, false if at end (and not repeating)
     */
    public boolean nextSong() {
        // TODO: Handle null current case
        // TODO: Handle repeat ONE mode (stay on current)
        // TODO: Handle repeat ALL mode (wrap to head if at end)
        // TODO: Move to next song
        // TODO: Return appropriate boolean
        return false;
    }
    
    /**
     * Moves to the previous song in the playlist.
     * 
     * @return true if moved to previous song, false if at beginning
     */
    public boolean previousSong() {
        // TODO: Handle null current case
        // TODO: Handle repeat ALL mode (wrap to tail if at beginning)
        // TODO: Move to previous song
        // TODO: Return appropriate boolean
        return false;
    }
    
    /**
     * Gets the current song being played.
     * 
     * @return The current song, or null if playlist is empty
     */
    public Song getCurrentSong() {
        // TODO: Return current song, or null if no current
        return null;
    }
    
    /**
     * Gets all songs in the playlist as a list.
     * 
     * @return List of all songs in order
     */
    public List<Song> getAllSongs() {
        // TODO: Traverse the linked list from head to tail
        // TODO: Collect all songs into a list
        // TODO: Handle circular connections (prevent infinite loop)
        return new ArrayList<>();
    }
    
    /**
     * Shuffles the playlist by randomly reordering songs.
     * Maintains the doubly linked list structure.
     */
    public void shuffle() {
        // TODO: Handle empty or single-song playlists
        // TODO: Get all songs, shuffle them, then rebuild the list
        // TODO: Update shuffled flag
        // TODO: Reset current to head
    }
    
    /**
     * Sets the repeat mode.
     * 
     * @param mode The repeat mode to set
     */
    public void setRepeatMode(RepeatMode mode) {
        // TODO: Set repeat mode
        // TODO: Update circular connections
    }
    
    /**
     * Updates circular connections based on repeat mode.
     */
    private void updateCircularConnections() {
        // TODO: If repeat mode is ALL, make the list circular (tail.next = head, head.previous = tail)
        // TODO: Otherwise, break circular connections (tail.next = null, head.previous = null)
    }
    
    /**
     * Merges another playlist into this one.
     * Adds all songs from the other playlist to the end of this one.
     * 
     * @param other The playlist to merge
     */
    public void mergePlaylist(Playlist other) {
        // TODO: Get all songs from other playlist
        // TODO: Add each song to this playlist
    }
    
    /**
     * Detects if there's a cycle in the playlist (for debugging).
     * Uses Floyd's cycle detection algorithm.
     * 
     * @return true if cycle detected, false otherwise
     */
    public boolean hasCycle() {
        // TODO: Implement Floyd's cycle detection algorithm
        // TODO: Use slow and fast pointers
        // TODO: Return true if they meet (cycle detected)
        return false;
    }
    
    /**
     * Gets the total duration of all songs in the playlist.
     * 
     * @return Total duration in seconds
     */
    public int getTotalDuration() {
        // TODO: Traverse the list and sum all song durations
        // TODO: Handle circular connections (prevent infinite loop)
        return 0;
    }
    
    /**
     * Gets the number of songs in the playlist.
     * Uses size tracking for O(1) performance.
     * 
     * @return Number of songs
     */
    public int getSongCount() {
        return songCount;
    }
    
    /**
     * Gets the playlist name.
     * 
     * @return The playlist name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Sets the playlist name.
     * 
     * @param name The new name
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Checks if the playlist is empty.
     * 
     * @return true if empty
     */
    public boolean isEmpty() {
        return songCount == 0;
    }
    
    /**
     * Clears all songs from the playlist.
     */
    public void clear() {
        // TODO: Reset all fields to empty state
        // TODO: Update circular connections
    }
    
    public RepeatMode getRepeatMode() {
        return repeatMode;
    }
    
    public boolean isShuffled() {
        return shuffled;
    }
}
