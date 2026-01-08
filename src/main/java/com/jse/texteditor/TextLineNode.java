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
    
    public String getText() {
        return text;
    }
    
    public void setText(String text) {
        this.text = text;
    }
    
    public TextLineNode getNext() {
        return next;
    }
    
    public void setNext(TextLineNode next) {
        this.next = next;
    }
    
    public TextLineNode getPrevious() {
        return previous;
    }
    
    public void setPrevious(TextLineNode previous) {
        this.previous = previous;
    }
}
