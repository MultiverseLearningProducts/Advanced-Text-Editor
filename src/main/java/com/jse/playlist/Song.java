package com.jse.playlist;

/**
 * Represents a song in a playlist.
 */
public class Song {
    private String title;
    private String artist;
    private int duration; // Duration in seconds
    
    /**
     * Constructs a new Song.
     * 
     * @param title Song title
     * @param artist Artist name
     * @param duration Duration in seconds
     */
    public Song(String title, String artist, int duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getArtist() {
        return artist;
    }
    
    public void setArtist(String artist) {
        this.artist = artist;
    }
    
    public int getDuration() {
        return duration;
    }
    
    public void setDuration(int duration) {
        this.duration = duration;
    }
    
    /**
     * Gets duration formatted as MM:SS.
     * 
     * @return Formatted duration string
     */
    public String getFormattedDuration() {
        int minutes = duration / 60;
        int seconds = duration % 60;
        return String.format("%d:%02d", minutes, seconds);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Song song = (Song) obj;
        return title != null ? title.equals(song.title) : song.title == null &&
               artist != null ? artist.equals(song.artist) : song.artist == null;
    }
    
    @Override
    public int hashCode() {
        int result = title != null ? title.hashCode() : 0;
        result = 31 * result + (artist != null ? artist.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s (%s)", artist, title, getFormattedDuration());
    }
}

