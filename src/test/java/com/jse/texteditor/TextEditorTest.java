package com.jse.texteditor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * Test cases for TextEditor implementation.
 */
public class TextEditorTest {
    
    private TextEditor editor;
    
    @BeforeEach
    void setUp() {
        editor = new TextEditor();
    }
    
    @Test
    void testEmptyEditor() {
        assertEquals(0, editor.getLineCount());
        assertNull(editor.getCurrentLine());
        assertTrue(editor.getAllLines().isEmpty());
    }
    
    @Test
    void testInsertFirstLine() {
        editor.insertLine("First line");
        assertEquals(1, editor.getLineCount());
        assertEquals("First line", editor.getCurrentLine());
        assertEquals(1, editor.getAllLines().size());
    }
    
    @Test
    void testInsertMultipleLines() {
        editor.insertLine("Line 1");
        editor.insertLine("Line 2");
        editor.insertLine("Line 3");
        
        assertEquals(3, editor.getLineCount());
        List<String> lines = editor.getAllLines();
        assertEquals(3, lines.size());
        assertEquals("Line 1", lines.get(0));
        assertEquals("Line 2", lines.get(1));
        assertEquals("Line 3", lines.get(2));
    }
    
    @Test
    void testMoveCursorForward() {
        editor.insertLine("Line 1");
        editor.insertLine("Line 2");
        editor.insertLine("Line 3");
        
        // Cursor should be at last inserted line (Line 3)
        assertEquals("Line 3", editor.getCurrentLine());
        
        // Move backward to Line 2
        assertTrue(editor.moveCursorBackward());
        assertEquals("Line 2", editor.getCurrentLine());
        
        // Move backward to Line 1
        assertTrue(editor.moveCursorBackward());
        assertEquals("Line 1", editor.getCurrentLine());
        
        // Can't move backward from first line
        assertFalse(editor.moveCursorBackward());
        assertEquals("Line 1", editor.getCurrentLine());
    }
    
    @Test
    void testMoveCursorBackward() {
        editor.insertLine("Line 1");
        editor.insertLine("Line 2");
        
        // Move cursor to beginning
        editor.moveCursorBackward();
        assertEquals("Line 1", editor.getCurrentLine());
        
        // Move forward
        assertTrue(editor.moveCursorForward());
        assertEquals("Line 2", editor.getCurrentLine());
        
        // Can't move forward from last line
        assertFalse(editor.moveCursorForward());
        assertEquals("Line 2", editor.getCurrentLine());
    }
    
    @Test
    void testDeleteLine() {
        editor.insertLine("Line 1");
        editor.insertLine("Line 2");
        editor.insertLine("Line 3");
        
        // Delete middle line
        editor.moveCursorBackward(); // Move to Line 2
        editor.deleteLine();
        
        assertEquals(2, editor.getLineCount());
        List<String> lines = editor.getAllLines();
        assertEquals("Line 1", lines.get(0));
        assertEquals("Line 3", lines.get(1));
    }
    
    @Test
    void testDeleteFirstLine() {
        editor.insertLine("Line 1");
        editor.insertLine("Line 2");
        
        editor.moveCursorBackward(); // Move to Line 1
        editor.deleteLine();
        
        assertEquals(1, editor.getLineCount());
        assertEquals("Line 2", editor.getCurrentLine());
    }
    
    @Test
    void testDeleteLastLine() {
        editor.insertLine("Line 1");
        editor.insertLine("Line 2");
        
        // Cursor is at Line 2 (last line)
        editor.deleteLine();
        
        assertEquals(1, editor.getLineCount());
        assertEquals("Line 1", editor.getCurrentLine());
    }
    
    @Test
    void testDeleteOnlyLine() {
        editor.insertLine("Only line");
        editor.deleteLine();
        
        assertEquals(0, editor.getLineCount());
        assertNull(editor.getCurrentLine());
        assertTrue(editor.getAllLines().isEmpty());
    }
    
    @Test
    void testUndoRedo() {
        editor.insertLine("Line 1");
        editor.insertLine("Line 2");
        
        // Undo should remove Line 2
        assertTrue(editor.undo());
        assertEquals(1, editor.getLineCount());
        assertEquals("Line 1", editor.getCurrentLine());
        
        // Redo should restore Line 2
        assertTrue(editor.redo());
        assertEquals(2, editor.getLineCount());
        assertEquals("Line 2", editor.getCurrentLine());
    }
    
    @Test
    void testMultipleUndoRedo() {
        editor.insertLine("Line 1");
        editor.insertLine("Line 2");
        editor.insertLine("Line 3");
        
        // Undo twice
        assertTrue(editor.undo());
        assertTrue(editor.undo());
        assertEquals(1, editor.getLineCount());
        
        // Redo once
        assertTrue(editor.redo());
        assertEquals(2, editor.getLineCount());
        
        // Redo again
        assertTrue(editor.redo());
        assertEquals(3, editor.getLineCount());
    }
    
    @Test
    void testUndoAtBeginning() {
        editor.insertLine("Line 1");
        
        // Can't undo if no previous state
        assertFalse(editor.undo());
        assertEquals(1, editor.getLineCount());
    }
    
    @Test
    void testRedoAtEnd() {
        editor.insertLine("Line 1");
        editor.insertLine("Line 2");
        
        // Can't redo if at latest state
        assertFalse(editor.redo());
        assertEquals(2, editor.getLineCount());
    }
    
    @Test
    void testCircularHistory() {
        editor.insertLine("Line 1");
        editor.insertLine("Line 2");
        editor.insertLine("Line 3");
        
        // Undo to beginning
        editor.undo();
        editor.undo();
        
        // Insert new line (should create new branch in history)
        editor.insertLine("New line");
        
        // Redo should not work now (we're on a new branch)
        assertFalse(editor.redo());
    }
    
    @Test
    void testGetAllLinesOrder() {
        editor.insertLine("First");
        editor.insertLine("Second");
        editor.insertLine("Third");
        
        List<String> lines = editor.getAllLines();
        assertEquals(3, lines.size());
        assertEquals("First", lines.get(0));
        assertEquals("Second", lines.get(1));
        assertEquals("Third", lines.get(2));
    }
    
    @Test
    void testGetLineCountPerformance() {
        // Add many lines
        for (int i = 0; i < 1000; i++) {
            editor.insertLine("Line " + i);
        }
        
        // getLineCount should be O(1), not O(n)
        long startTime = System.nanoTime();
        int count = editor.getLineCount();
        long endTime = System.nanoTime();
        
        assertEquals(1000, count);
        // Should complete very quickly (less than 1ms for O(1) operation)
        assertTrue((endTime - startTime) < 1_000_000, "getLineCount should be O(1)");
    }
}

