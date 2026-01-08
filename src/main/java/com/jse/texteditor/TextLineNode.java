package com.jse.texteditor;

/**
 * Represents a node in a doubly linked list for storing text lines.
 * Each node contains text data and references to the next and previous nodes.
 */
public class TextLineNode {
    private String text;
    private TextLineNode next;
    private TextLineNode previous;
    
    /**
     * Constructs a new TextLineNode with the given text.
     * 
     * @param text The text content for this line
     */
    public TextLineNode(String text) {
        this.text = text;
        this.next = null;
        this.previous = null;
    }
    
    // TODO: Add getter and setter methods for text, next, and previous
    
    // TODO: Implement getText() method
    
    // TODO: Implement setText(String text) method
    
    // TODO: Implement getNext() method
    
    // TODO: Implement setNext(TextLineNode next) method
    
    // TODO: Implement getPrevious() method
    
    // TODO: Implement setPrevious(TextLineNode previous) method
}

