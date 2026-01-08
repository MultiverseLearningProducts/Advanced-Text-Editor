package com.jse.playlist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages multiple playlists.
 */
public class PlaylistManager {
    private Map<String, Playlist> playlists;
    private Playlist currentPlaylist;
    
    /**
     * Constructs a new PlaylistManager.
     */
    public PlaylistManager() {
        this.playlists = new HashMap<>();
        this.currentPlaylist = null;
    }
    
    /**
     * Creates a new playlist.
     * 
     * @param name The name of the playlist
     * @return The created playlist
     */
    public Playlist createPlaylist(String name) {
        if (playlists.containsKey(name)) {
            throw new IllegalArgumentException("Playlist already exists: " + name);
        }
        
        Playlist playlist = new Playlist(name);
        playlists.put(name, playlist);
        return playlist;
    }
    
    /**
     * Gets a playlist by name.
     * 
     * @param name The playlist name
     * @return The playlist, or null if not found
     */
    public Playlist getPlaylist(String name) {
        return playlists.get(name);
    }
    
    /**
     * Deletes a playlist.
     * 
     * @param name The name of the playlist to delete
     * @return true if deleted, false if not found
     */
    public boolean deletePlaylist(String name) {
        Playlist removed = playlists.remove(name);
        if (removed != null) {
            if (currentPlaylist == removed) {
                currentPlaylist = null;
            }
            return true;
        }
        return false;
    }
    
    /**
     * Sets the current active playlist.
     * 
     * @param name The name of the playlist to activate
     * @return true if set, false if playlist not found
     */
    public boolean setCurrentPlaylist(String name) {
        Playlist playlist = playlists.get(name);
        if (playlist != null) {
            currentPlaylist = playlist;
            return true;
        }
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
        return new ArrayList<>(playlists.keySet());
    }
    
    /**
     * Renames a playlist.
     * 
     * @param oldName The current name
     * @param newName The new name
     * @return true if renamed, false if old name not found or new name exists
     */
    public boolean renamePlaylist(String oldName, String newName) {
        if (!playlists.containsKey(oldName)) {
            return false; // Old name doesn't exist
        }
        
        if (playlists.containsKey(newName)) {
            return false; // New name already exists
        }
        
        Playlist playlist = playlists.remove(oldName);
        playlist.setName(newName);
        playlists.put(newName, playlist);
        
        if (currentPlaylist == playlist) {
            // Update reference if it's the current playlist
            currentPlaylist = playlist;
        }
        
        return true;
    }
}
