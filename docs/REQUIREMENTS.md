# Text Editor Requirements Document

## Functional Requirements

### FR1: Text Line Management
- The editor must support inserting text lines at the current cursor position
- The editor must support deleting the line at the current cursor position
- The editor must maintain all lines in order from first to last
- The editor must track the total number of lines efficiently (O(1))

### FR2: Cursor Movement
- The editor must support moving the cursor forward to the next line
- The editor must support moving the cursor backward to the previous line
- The cursor must not move beyond the boundaries (first/last line)
- The cursor position must be maintained after insert/delete operations

### FR3: Undo/Redo Functionality
- The editor must support undoing the last operation
- The editor must support redoing the last undone operation
- History must be maintained in a circular structure
- New operations after undo must create a new history branch

### FR4: State Management
- The editor must save state before each modification operation
- State must include all text lines and cursor position
- State restoration must rebuild the editor structure correctly

## Technical Requirements

### TR1: Data Structures
- Use doubly linked list (TextLineNode) for text lines
- Use circular linked list (HistoryNode) for undo/redo history
- Maintain head and tail pointers for efficient operations
- Maintain size counter for O(1) line count operations

### TR2: Performance
- Line count operation must be O(1)
- Cursor movement must be O(1)
- Insert/delete operations must be O(1) at cursor position
- State saving should be efficient but not necessarily O(1)

### TR3: Edge Cases
- Handle empty editor (no lines)
- Handle single line editor
- Handle cursor at boundaries
- Handle history overflow (circular wrap)
- Prevent null pointer exceptions

## Implementation Guidelines

### Doubly Linked List Structure
```
TextLineNode {
    String text
    TextLineNode next
    TextLineNode previous
}
```

### Circular History Structure
```
HistoryNode {
    EditorState state
    HistoryNode next
    HistoryNode previous
}
```

### Cursor Management
- Cursor should point to the current TextLineNode
- After insertion, cursor moves to the new node
- After deletion, cursor moves to next node (or previous if at end)

### History Management
- Save state before each insert/delete operation
- Maintain currentHistory pointer for undo/redo navigation
- When new operation occurs after undo, create new branch (clear future history)

## Testing Requirements

All test cases must pass:
- Empty editor operations
- Single line operations
- Multiple line operations
- Cursor movement in all directions
- Delete operations at all positions
- Undo/redo functionality
- Edge case handling
- Performance requirements (O(1) operations)

