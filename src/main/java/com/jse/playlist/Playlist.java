package com.jse.playlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Playlist implementation using doubly linked lists for song navigation
 * and circular linked lists for repeat functionality.
 * 
 * This builds on the linked list concepts from the text editor solution:
 * - Doubly linked list structure (similar to TextLineNode/TextEditor)
 * - Current pointer navigation (similar to cursor)
 * - Circular connections for repeat functionality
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
        this.name = name;
        this.head = null;
        this.tail = null;
        this.current = null;
        this.songCount = 0;
        this.repeatMode = RepeatMode.NONE;
        this.shuffled = false;
    }
    
    /**
     * Adds a song to the end of the playlist.
     * 
     * @param song The song to add
     */
    public void addSong(Song song) {
        SongNode newNode = new SongNode(song);
        
        if (head == null) {
            // Empty playlist
            head = newNode;
            tail = newNode;
            current = newNode;
            songCount = 1;
        } else {
            // Add to end
            tail.setNext(newNode);
            newNode.setPrevious(tail);
            tail = newNode;
            if (current == null) {
                current = newNode;
            }
            songCount++;
        }
        
        updateCircularConnections();
    }
    
    /**
     * Adds a song at a specific position (0-based index).
     * 
     * @param song The song to add
     * @param index The position to insert at
     */
    public void addSongAt(Song song, int index) {
        if (index < 0 || index > songCount) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        
        SongNode newNode = new SongNode(song);
        
        if (head == null || index == songCount) {
            // Add to end
            addSong(song);
            return;
        }
        
        if (index == 0) {
            // Add at beginning
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
            if (current == null) {
                current = newNode;
            }
            songCount++;
        } else {
            // Insert in middle
            SongNode current = head;
            for (int i = 0; i < index; i++) {
                current = current.getNext();
            }
            
            SongNode prev = current.getPrevious();
            newNode.setNext(current);
            newNode.setPrevious(prev);
            current.setPrevious(newNode);
            if (prev != null) {
                prev.setNext(newNode);
            }
            songCount++;
        }
        
        updateCircularConnections();
    }
    
    /**
     * Removes the current song from the playlist.
     * Moves to next song if available, otherwise previous song.
     */
    public void removeCurrentSong() {
        if (current == null || head == null) {
            return;
        }
        
        if (songCount == 1) {
            // Single song
            head = null;
            tail = null;
            current = null;
            songCount = 0;
        } else if (current == head) {
            // Remove head
            head = head.getNext();
            head.setPrevious(null);
            current = head;
            songCount--;
        } else if (current == tail) {
            // Remove tail
            tail = tail.getPrevious();
            tail.setNext(null);
            current = tail;
            songCount--;
        } else {
            // Remove in middle
            SongNode prev = current.getPrevious();
            SongNode next = current.getNext();
            prev.setNext(next);
            next.setPrevious(prev);
            current = next;
            songCount--;
        }
        
        updateCircularConnections();
    }
    
    /**
     * Removes a song by title.
     * 
     * @param title The title of the song to remove
     * @return true if song was found and removed, false otherwise
     */
    public boolean removeSong(String title) {
        SongNode nodeToRemove = null;
        SongNode current = head;
        
        while (current != null) {
            if (current.getSong().getTitle().equals(title)) {
                nodeToRemove = current;
                break;
            }
            current = current.getNext();
        }
        
        if (nodeToRemove == null) {
            return false;
        }
        
        // Temporarily set current to nodeToRemove, then remove
        SongNode savedCurrent = this.current;
        this.current = nodeToRemove;
        removeCurrentSong();
        
        // Restore current if it wasn't the removed node
        if (savedCurrent != nodeToRemove) {
            this.current = savedCurrent;
        }
        
        return true;
    }
    
    /**
     * Moves to the next song in the playlist.
     * Handles repeat modes appropriately.
     * 
     * @return true if moved to next song, false if at end (and not repeating)
     */
    public boolean nextSong() {
        if (current == null) {
            return false;
        }
        
        if (repeatMode == RepeatMode.ONE) {
            // Stay on current song
            return false;
        }
        
        if (current.getNext() == null) {
            // At end
            if (repeatMode == RepeatMode.ALL) {
                // Wrap to head
                current = head;
                return true;
            }
            return false;
        }
        
        current = current.getNext();
        return true;
    }
    
    /**
     * Moves to the previous song in the playlist.
     * 
     * @return true if moved to previous song, false if at beginning
     */
    public boolean previousSong() {
        if (current == null) {
            return false;
        }
        
        if (current.getPrevious() == null) {
            // At beginning
            if (repeatMode == RepeatMode.ALL) {
                // Wrap to tail
                current = tail;
                return true;
            }
            return false;
        }
        
        current = current.getPrevious();
        return true;
    }
    
    /**
     * Gets the current song being played.
     * 
     * @return The current song, or null if playlist is empty
     */
    public Song getCurrentSong() {
        if (current == null) {
            return null;
        }
        return current.getSong();
    }
    
    /**
     * Gets all songs in the playlist as a list.
     * 
     * @return List of all songs in order
     */
    public List<Song> getAllSongs() {
        List<Song> songs = new ArrayList<>();
        SongNode current = head;
        while (current != null) {
            songs.add(current.getSong());
            current = current.getNext();
            // Prevent infinite loop if circular connection exists
            if (current == head) {
                break;
            }
        }
        return songs;
    }
    
    /**
     * Shuffles the playlist by randomly reordering songs.
     * Maintains the doubly linked list structure.
     */
    public void shuffle() {
        if (songCount <= 1) {
            return;
        }
        
        List<Song> songs = getAllSongs();
        Collections.shuffle(songs);
        
        // Rebuild list with shuffled order
        clear();
        for (Song song : songs) {
            addSong(song);
        }
        
        shuffled = true;
        current = head;
    }
    
    /**
     * Unshuffles the playlist, restoring original order.
     * Note: This only works if you track original order (optional enhancement)
     */
    public void unshuffle() {
        shuffled = false;
        // Note: Without tracking original order, we can't fully restore
        // This is a limitation - in a real system, you'd track original order
    }
    
    /**
     * Sets the repeat mode.
     * 
     * @param mode The repeat mode to set
     */
    public void setRepeatMode(RepeatMode mode) {
        this.repeatMode = mode;
        updateCircularConnections();
    }
    
    /**
     * Updates circular connections based on repeat mode.
     */
    private void updateCircularConnections() {
        if (repeatMode == RepeatMode.ALL && head != null && tail != null) {
            // Make circular
            tail.setNext(head);
            head.setPrevious(tail);
        } else {
            // Break circular connections
            if (tail != null) {
                tail.setNext(null);
            }
            if (head != null) {
                head.setPrevious(null);
            }
        }
    }
    
    /**
     * Merges another playlist into this one.
     * Adds all songs from the other playlist to the end of this one.
     * 
     * @param other The playlist to merge
     */
    public void mergePlaylist(Playlist other) {
        List<Song> otherSongs = other.getAllSongs();
        for (Song song : otherSongs) {
            addSong(song);
        }
    }
    
    /**
     * Detects if there's a cycle in the playlist (for debugging).
     * Uses Floyd's cycle detection algorithm.
     * 
     * @return true if cycle detected, false otherwise
     */
    public boolean hasCycle() {
        if (head == null || head.getNext() == null) {
            return false;
        }
        
        SongNode slow = head;
        SongNode fast = head.getNext();
        
        while (fast != null && fast.getNext() != null) {
            if (slow == fast) {
                return true; // Cycle detected
            }
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }
        
        return false;
    }
    
    /**
     * Finds a song by title.
     * 
     * @param title The title to search for
     * @return The song if found, null otherwise
     */
    public Song findSong(String title) {
        SongNode current = head;
        while (current != null) {
            if (current.getSong().getTitle().equals(title)) {
                return current.getSong();
            }
            current = current.getNext();
            // Prevent infinite loop
            if (current == head) {
                break;
            }
        }
        return null;
    }
    
    /**
     * Gets the total duration of all songs in the playlist.
     * 
     * @return Total duration in seconds
     */
    public int getTotalDuration() {
        int total = 0;
        SongNode current = head;
        while (current != null) {
            total += current.getSong().getDuration();
            current = current.getNext();
            // Prevent infinite loop
            if (current == head) {
                break;
            }
        }
        return total;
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
        head = null;
        tail = null;
        current = null;
        songCount = 0;
        updateCircularConnections();
    }
    
    public RepeatMode getRepeatMode() {
        return repeatMode;
    }
    
    public boolean isShuffled() {
        return shuffled;
    }
}
