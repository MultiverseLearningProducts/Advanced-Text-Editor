package com.jse.texteditor;

import java.util.ArrayList;
import java.util.List;

/**
 * Advanced text editor implementation using doubly linked lists for text lines
 * and circular linked lists for undo/redo history.
 */
public class TextEditor {
    // Doubly linked list for text lines
    private TextLineNode head;
    private TextLineNode tail;
    private TextLineNode cursor; // Current cursor position
    private int lineCount; // Optimization: track size for O(1) operations
    
    // Circular linked list for undo/redo history
    private HistoryNode historyHead;
    private HistoryNode currentHistory; // Current position in history
    
    /**
     * Constructs a new empty TextEditor.
     */
    public TextEditor() {
        this.head = null;
        this.tail = null;
        this.cursor = null;
        this.lineCount = 0;
        this.historyHead = null;
        this.currentHistory = null;
    }
    
    /**
     * Inserts a new line at the current cursor position.
     * If the editor is empty, creates the first line.
     * 
     * @param text The text content for the new line
     */
    public void insertLine(String text) {
        TextLineNode newNode = new TextLineNode(text);
        
        if (head == null) {
            // Empty list case
            head = newNode;
            tail = newNode;
            cursor = newNode;
            lineCount = 1;
        } else if (cursor == null) {
            // Cursor is null, insert at end
            tail.setNext(newNode);
            newNode.setPrevious(tail);
            tail = newNode;
            cursor = newNode;
            lineCount++;
        } else if (cursor == head) {
            // Insert before head
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
            cursor = newNode;
            lineCount++;
        } else {
            // Insert at cursor position (before cursor)
            TextLineNode prev = cursor.getPrevious();
            newNode.setNext(cursor);
            newNode.setPrevious(prev);
            cursor.setPrevious(newNode);
            if (prev != null) {
                prev.setNext(newNode);
            }
            cursor = newNode;
            lineCount++;
        }
        
        saveState();
    }
    
    /**
     * Deletes the line at the current cursor position.
     * Moves cursor to the next line if available, otherwise to previous line.
     */
    public void deleteLine() {
        if (cursor == null || head == null) {
            return; // Nothing to delete
        }
        
        if (lineCount == 1) {
            // Single node case
            head = null;
            tail = null;
            cursor = null;
            lineCount = 0;
        } else if (cursor == head) {
            // Delete head
            head = head.getNext();
            head.setPrevious(null);
            cursor = head;
            lineCount--;
        } else if (cursor == tail) {
            // Delete tail
            tail = tail.getPrevious();
            tail.setNext(null);
            cursor = tail;
            lineCount--;
        } else {
            // Delete in middle
            TextLineNode prev = cursor.getPrevious();
            TextLineNode next = cursor.getNext();
            prev.setNext(next);
            next.setPrevious(prev);
            cursor = next; // Move cursor to next node
            lineCount--;
        }
        
        saveState();
    }
    
    /**
     * Moves the cursor forward to the next line.
     * Does nothing if already at the last line.
     * 
     * @return true if cursor was moved, false if already at end
     */
    public boolean moveCursorForward() {
        if (cursor == null || cursor.getNext() == null) {
            return false;
        }
        cursor = cursor.getNext();
        return true;
    }
    
    /**
     * Moves the cursor backward to the previous line.
     * Does nothing if already at the first line.
     * 
     * @return true if cursor was moved, false if already at beginning
     */
    public boolean moveCursorBackward() {
        if (cursor == null || cursor.getPrevious() == null) {
            return false;
        }
        cursor = cursor.getPrevious();
        return true;
    }
    
    /**
     * Gets the text content of the line at the current cursor position.
     * 
     * @return The text at cursor, or null if editor is empty
     */
    public String getCurrentLine() {
        if (cursor == null) {
            return null;
        }
        return cursor.getText();
    }
    
    /**
     * Gets the total number of lines in the editor.
     * Uses size tracking for O(1) performance.
     * 
     * @return The number of lines
     */
    public int getLineCount() {
        return lineCount;
    }
    
    /**
     * Gets all lines as a list, in order from head to tail.
     * 
     * @return A list of all text lines
     */
    public List<String> getAllLines() {
        List<String> lines = new ArrayList<>();
        TextLineNode current = head;
        while (current != null) {
            lines.add(current.getText());
            current = current.getNext();
        }
        return lines;
    }
    
    /**
     * Saves the current editor state to history.
     * Creates a new history node and adds it to the circular history list.
     */
    private void saveState() {
        List<String> lines = getAllLines();
        int cursorIndex = getCursorIndex();
        EditorState state = new EditorState(lines, cursorIndex);
        HistoryNode newNode = new HistoryNode(state);
        
        if (historyHead == null) {
            // First history node
            historyHead = newNode;
            historyHead.setNext(historyHead);
            historyHead.setPrevious(historyHead);
            currentHistory = historyHead;
        } else {
            // Add to circular list
            // If we're not at the latest state, clear future history
            if (currentHistory != null && currentHistory.getNext() != historyHead) {
                // We're in the middle of history, so we need to create a new branch
                HistoryNode next = currentHistory.getNext();
                // Break the circular link temporarily
                currentHistory.setNext(newNode);
                newNode.setPrevious(currentHistory);
                newNode.setNext(historyHead);
                historyHead.setPrevious(newNode);
            } else {
                // Add after current history
                HistoryNode oldNext = currentHistory != null ? currentHistory.getNext() : historyHead;
                if (currentHistory != null) {
                    currentHistory.setNext(newNode);
                }
                newNode.setPrevious(currentHistory != null ? currentHistory : historyHead);
                newNode.setNext(oldNext);
                if (oldNext != null) {
                    oldNext.setPrevious(newNode);
                }
                if (currentHistory == null) {
                    historyHead = newNode;
                }
            }
            currentHistory = newNode;
        }
    }
    
    /**
     * Undoes the last operation, restoring the previous editor state.
     * 
     * @return true if undo was successful, false if no history available
     */
    public boolean undo() {
        if (currentHistory == null || currentHistory.getPrevious() == null) {
            return false;
        }
        
        // Move to previous state
        currentHistory = currentHistory.getPrevious();
        
        // Restore state
        restoreState(currentHistory.getState());
        return true;
    }
    
    /**
     * Redoes the last undone operation, restoring the next editor state.
     * 
     * @return true if redo was successful, false if no future state available
     */
    public boolean redo() {
        if (currentHistory == null || currentHistory.getNext() == null) {
            return false;
        }
        
        // Check if we're at the latest state (circular check)
        HistoryNode next = currentHistory.getNext();
        if (next == historyHead && currentHistory != historyHead.getPrevious()) {
            // We're at the end, can't redo
            return false;
        }
        
        // Move to next state
        currentHistory = next;
        
        // Restore state
        restoreState(currentHistory.getState());
        return true;
    }
    
    /**
     * Restores the editor state from a HistoryNode.
     * 
     * @param state The editor state to restore
     */
    private void restoreState(EditorState state) {
        // Clear current editor
        head = null;
        tail = null;
        cursor = null;
        lineCount = 0;
        
        // Rebuild doubly linked list from state
        List<String> lines = state.getLines();
        if (lines.isEmpty()) {
            return;
        }
        
        TextLineNode previousNode = null;
        for (int i = 0; i < lines.size(); i++) {
            TextLineNode newNode = new TextLineNode(lines.get(i));
            if (i == 0) {
                head = newNode;
            }
            if (previousNode != null) {
                previousNode.setNext(newNode);
                newNode.setPrevious(previousNode);
            }
            previousNode = newNode;
            if (i == lines.size() - 1) {
                tail = newNode;
            }
        }
        
        lineCount = lines.size();
        
        // Set cursor to appropriate position
        int cursorIndex = state.getCursorPosition();
        if (cursorIndex >= 0 && cursorIndex < lines.size()) {
            TextLineNode current = head;
            for (int i = 0; i < cursorIndex; i++) {
                current = current.getNext();
            }
            cursor = current;
        } else if (!lines.isEmpty()) {
            // Default to last line if index is invalid
            cursor = tail;
        }
    }
    
    /**
     * Gets the current cursor position as an index (0-based).
     * 
     * @return The cursor position index, or -1 if editor is empty
     */
    private int getCursorIndex() {
        if (cursor == null || head == null) {
            return -1;
        }
        
        int index = 0;
        TextLineNode current = head;
        while (current != null && current != cursor) {
            index++;
            current = current.getNext();
        }
        
        return current == cursor ? index : -1;
    }
}
