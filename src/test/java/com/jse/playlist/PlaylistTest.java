package com.jse.playlist;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * Test cases for Playlist implementation.
 */
public class PlaylistTest {
    
    private Playlist playlist;
    
    @BeforeEach
    void setUp() {
        playlist = new Playlist("Test Playlist");
    }
    
    @Test
    void testCreateEmptyPlaylist() {
        assertTrue(playlist.isEmpty());
        assertEquals(0, playlist.getSongCount());
        assertNull(playlist.getCurrentSong());
    }
    
    @Test
    void testAddSong() {
        Song song = new Song("Song 1", "Artist 1", 180);
        playlist.addSong(song);
        
        assertEquals(1, playlist.getSongCount());
        assertEquals(song, playlist.getCurrentSong());
    }
    
    @Test
    void testAddMultipleSongs() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        playlist.addSong(new Song("Song 3", "Artist 3", 150));
        
        assertEquals(3, playlist.getSongCount());
        List<Song> songs = playlist.getAllSongs();
        assertEquals(3, songs.size());
    }
    
    @Test
    void testNextSong() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        
        assertEquals("Song 1", playlist.getCurrentSong().getTitle());
        assertTrue(playlist.nextSong());
        assertEquals("Song 2", playlist.getCurrentSong().getTitle());
        assertFalse(playlist.nextSong()); // At end, no repeat
    }
    
    @Test
    void testPreviousSong() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        
        playlist.nextSong(); // Move to Song 2
        assertTrue(playlist.previousSong());
        assertEquals("Song 1", playlist.getCurrentSong().getTitle());
        assertFalse(playlist.previousSong()); // At beginning
    }
    
    @Test
    void testRepeatAll() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        
        playlist.setRepeatMode(RepeatMode.ALL);
        playlist.nextSong(); // Move to Song 2
        playlist.nextSong(); // Should wrap to Song 1
        
        assertEquals("Song 1", playlist.getCurrentSong().getTitle());
    }
    
    @Test
    void testRepeatOne() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        
        playlist.setRepeatMode(RepeatMode.ONE);
        playlist.nextSong(); // Should stay on Song 1
        
        assertEquals("Song 1", playlist.getCurrentSong().getTitle());
    }
    
    @Test
    void testRemoveCurrentSong() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        playlist.addSong(new Song("Song 3", "Artist 3", 150));
        
        playlist.nextSong(); // Move to Song 2
        playlist.removeCurrentSong();
        
        assertEquals(2, playlist.getSongCount());
        assertEquals("Song 3", playlist.getCurrentSong().getTitle()); // Should move to next
    }
    
    @Test
    void testRemoveSongByTitle() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        
        assertTrue(playlist.removeSong("Song 1"));
        assertEquals(1, playlist.getSongCount());
        assertEquals("Song 2", playlist.getCurrentSong().getTitle());
    }
    
    @Test
    void testShuffle() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        playlist.addSong(new Song("Song 3", "Artist 3", 150));
        
        List<Song> originalOrder = playlist.getAllSongs();
        playlist.shuffle();
        List<Song> shuffledOrder = playlist.getAllSongs();
        
        // Should still have same songs (just reordered)
        assertEquals(originalOrder.size(), shuffledOrder.size());
        // Order might be different (though could be same by chance)
    }
    
    @Test
    void testMergePlaylist() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        
        Playlist other = new Playlist("Other");
        other.addSong(new Song("Song 2", "Artist 2", 200));
        other.addSong(new Song("Song 3", "Artist 3", 150));
        
        playlist.mergePlaylist(other);
        
        assertEquals(3, playlist.getSongCount());
        List<Song> songs = playlist.getAllSongs();
        assertEquals("Song 1", songs.get(0).getTitle());
        assertEquals("Song 2", songs.get(1).getTitle());
        assertEquals("Song 3", songs.get(2).getTitle());
    }
    
    @Test
    void testFindSong() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        
        Song found = playlist.findSong("Song 2");
        assertNotNull(found);
        assertEquals("Song 2", found.getTitle());
        
        Song notFound = playlist.findSong("Song 99");
        assertNull(notFound);
    }
    
    @Test
    void testGetTotalDuration() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        playlist.addSong(new Song("Song 3", "Artist 3", 150));
        
        assertEquals(530, playlist.getTotalDuration());
    }
    
    @Test
    void testCycleDetection() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        
        // Without repeat ALL, should not have cycle
        assertFalse(playlist.hasCycle());
        
        // With repeat ALL, should have cycle
        playlist.setRepeatMode(RepeatMode.ALL);
        assertTrue(playlist.hasCycle());
    }
    
    @Test
    void testClear() {
        playlist.addSong(new Song("Song 1", "Artist 1", 180));
        playlist.addSong(new Song("Song 2", "Artist 2", 200));
        
        playlist.clear();
        
        assertTrue(playlist.isEmpty());
        assertEquals(0, playlist.getSongCount());
        assertNull(playlist.getCurrentSong());
    }
}

