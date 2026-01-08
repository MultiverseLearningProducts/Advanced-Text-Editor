package com.jse.texteditor;

/**
 * Represents a node in a circular linked list for undo/redo history.
 * Each node stores an EditorState snapshot and references to next and previous history states.
 */
public class HistoryNode {
    private EditorState state;
    private HistoryNode next;
    private HistoryNode previous;
    
    /**
     * Constructs a new HistoryNode with the given editor state.
     * 
     * @param state The editor state snapshot
     */
    public HistoryNode(EditorState state) {
        this.state = state;
        this.next = null;
        this.previous = null;
    }
    
    public EditorState getState() {
        return state;
    }
    
    public void setState(EditorState state) {
        this.state = state;
    }
    
    public HistoryNode getNext() {
        return next;
    }
    
    public void setNext(HistoryNode next) {
        this.next = next;
    }
    
    public HistoryNode getPrevious() {
        return previous;
    }
    
    public void setPrevious(HistoryNode previous) {
        this.previous = previous;
    }
}
