package com.jse.playlist;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * Test cases for PlaylistManager implementation.
 */
public class PlaylistManagerTest {
    
    private PlaylistManager manager;
    
    @BeforeEach
    void setUp() {
        manager = new PlaylistManager();
    }
    
    @Test
    void testCreatePlaylist() {
        Playlist playlist = manager.createPlaylist("My Playlist");
        
        assertNotNull(playlist);
        assertEquals("My Playlist", playlist.getName());
        assertNotNull(manager.getPlaylist("My Playlist"));
    }
    
    @Test
    void testGetPlaylist() {
        manager.createPlaylist("Playlist 1");
        
        Playlist found = manager.getPlaylist("Playlist 1");
        assertNotNull(found);
        assertEquals("Playlist 1", found.getName());
        
        Playlist notFound = manager.getPlaylist("Nonexistent");
        assertNull(notFound);
    }
    
    @Test
    void testDeletePlaylist() {
        manager.createPlaylist("Playlist 1");
        
        assertTrue(manager.deletePlaylist("Playlist 1"));
        assertNull(manager.getPlaylist("Playlist 1"));
    }
    
    @Test
    void testSetCurrentPlaylist() {
        manager.createPlaylist("Playlist 1");
        
        assertTrue(manager.setCurrentPlaylist("Playlist 1"));
        assertEquals("Playlist 1", manager.getCurrentPlaylist().getName());
    }
    
    @Test
    void testGetAllPlaylistNames() {
        manager.createPlaylist("Playlist 1");
        manager.createPlaylist("Playlist 2");
        manager.createPlaylist("Playlist 3");
        
        List<String> names = manager.getAllPlaylistNames();
        assertEquals(3, names.size());
        assertTrue(names.contains("Playlist 1"));
        assertTrue(names.contains("Playlist 2"));
        assertTrue(names.contains("Playlist 3"));
    }
    
    @Test
    void testRenamePlaylist() {
        manager.createPlaylist("Old Name");
        
        assertTrue(manager.renamePlaylist("Old Name", "New Name"));
        assertNull(manager.getPlaylist("Old Name"));
        assertNotNull(manager.getPlaylist("New Name"));
    }
}

