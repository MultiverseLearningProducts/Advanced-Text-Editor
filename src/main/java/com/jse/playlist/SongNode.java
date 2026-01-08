package com.jse.playlist;

/**
 * Represents a node in a doubly linked list for storing songs.
 * Similar structure to TextLineNode from the text editor solution.
 */
public class SongNode {
    private Song song;
    private SongNode next;
    private SongNode previous;
    
    /**
     * Constructs a new SongNode with the given song.
     * 
     * @param song The song data
     */
    public SongNode(Song song) {
        this.song = song;
        this.next = null;
        this.previous = null;
    }
    
    public Song getSong() {
        return song;
    }
    
    public void setSong(Song song) {
        this.song = song;
    }
    
    public SongNode getNext() {
        return next;
    }
    
    public void setNext(SongNode next) {
        this.next = next;
    }
    
    public SongNode getPrevious() {
        return previous;
    }
    
    public void setPrevious(SongNode previous) {
        this.previous = previous;
    }
}

