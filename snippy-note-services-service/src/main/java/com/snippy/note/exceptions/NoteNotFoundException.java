package com.snippy.note.exceptions;

/**
 * Custom exception thrown when a note is not found.
 * Follows Single Responsibility Principle by handling only note not found scenarios.
 */
public class NoteNotFoundException extends RuntimeException {
    
    public NoteNotFoundException(String message) {
        super(message);
    }
    
    public NoteNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
