package com.example.notes_app.exception;


public class NoteNotFoundException extends Exception{
    public NoteNotFoundException(String message) {
        super(message);
    }
}
