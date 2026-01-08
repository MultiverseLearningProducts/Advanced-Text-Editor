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
    
    // TODO: Add getter and setter methods for state, next, and previous
    
    // TODO: Implement getState() method
    
    // TODO: Implement setState(EditorState state) method
    
    // TODO: Implement getNext() method
    
    // TODO: Implement setNext(HistoryNode next) method
    
    // TODO: Implement getPrevious() method
    
    // TODO: Implement setPrevious(HistoryNode previous) method
}

