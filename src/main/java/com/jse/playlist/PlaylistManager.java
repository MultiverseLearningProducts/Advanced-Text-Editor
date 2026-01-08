package com.jse.playlist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages multiple playlists.
 * 
 * TODO: Implement all methods to manage multiple playlists.
 */
public class PlaylistManager {
    private Map<String, Playlist> playlists;
    private Playlist currentPlaylist;
    
    /**
     * Constructs a new PlaylistManager.
     */
    public PlaylistManager() {
        // TODO: Initialize playlists map and currentPlaylist
    }
    
    /**
     * Creates a new playlist.
     * 
     * @param name The name of the playlist
     * @return The created playlist
     */
    public Playlist createPlaylist(String name) {
        // TODO: Check if playlist already exists (throw exception if so)
        // TODO: Create new playlist and add to map
        // TODO: Return the created playlist
        return null;
    }
    
    /**
     * Gets a playlist by name.
     * 
     * @param name The playlist name
     * @return The playlist, or null if not found
     */
    public Playlist getPlaylist(String name) {
        // TODO: Return playlist from map, or null if not found
        return null;
    }
    
    /**
     * Deletes a playlist.
     * 
     * @param name The name of the playlist to delete
     * @return true if deleted, false if not found
     */
    public boolean deletePlaylist(String name) {
        // TODO: Remove playlist from map
        // TODO: If it was the current playlist, set currentPlaylist to null
        // TODO: Return true if deleted, false if not found
        return false;
    }
    
    /**
     * Sets the current active playlist.
     * 
     * @param name The name of the playlist to activate
     * @return true if set, false if playlist not found
     */
    public boolean setCurrentPlaylist(String name) {
        // TODO: Get playlist from map
        // TODO: Set as current if found, return true
        // TODO: Return false if not found
        return false;
    }
    
    /**
     * Gets the current active playlist.
     * 
     * @return The current playlist, or null if none selected
     */
    public Playlist getCurrentPlaylist() {
        return currentPlaylist;
    }
    
    /**
     * Gets all playlist names.
     * 
     * @return List of playlist names
     */
    public List<String> getAllPlaylistNames() {
        // TODO: Return list of all playlist names
        return new ArrayList<>();
    }
    
    /**
     * Renames a playlist.
     * 
     * @param oldName The current name
     * @param newName The new name
     * @return true if renamed, false if old name not found or new name exists
     */
    public boolean renamePlaylist(String oldName, String newName) {
        // TODO: Check if old name exists
        // TODO: Check if new name already exists
        // TODO: Remove old entry, update playlist name, add with new name
        // TODO: Update currentPlaylist reference if needed
        // TODO: Return true if renamed, false otherwise
        return false;
    }
}
