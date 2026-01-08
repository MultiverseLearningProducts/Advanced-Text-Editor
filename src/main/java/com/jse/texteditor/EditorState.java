package com.jse.texteditor;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a snapshot of the editor state for undo/redo functionality.
 * Stores all text lines and the current cursor position.
 */
public class EditorState {
    private List<String> lines;
    private int cursorPosition;
    
    /**
     * Constructs a new EditorState with the given lines and cursor position.
     * 
     * @param lines The list of text lines
     * @param cursorPosition The current cursor position
     */
    public EditorState(List<String> lines, int cursorPosition) {
        this.lines = new ArrayList<>(lines); // Create a copy to avoid reference issues
        this.cursorPosition = cursorPosition;
    }
    
    /**
     * Gets the list of text lines in this state.
     * 
     * @return A copy of the lines list
     */
    public List<String> getLines() {
        return new ArrayList<>(lines);
    }
    
    /**
     * Gets the cursor position in this state.
     * 
     * @return The cursor position
     */
    public int getCursorPosition() {
        return cursorPosition;
    }
}

