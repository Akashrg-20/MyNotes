package com.example.notes_app.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoteNotFoundException.class)
    public ResponseEntity<?> noteNotFoundEx(Exception ex){
        Map<String,Object> errorMsg =new HashMap<>();
        errorMsg.put("message",ex.getMessage());
        errorMsg.put("status", HttpStatus.NOT_FOUND);
        errorMsg.put("timestamp", LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMsg);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> globalEx(Exception ex){
        Map<String,Object> errorMsg =new HashMap<>();
        errorMsg.put("message",ex.getMessage());
        errorMsg.put("status", HttpStatus.BAD_REQUEST);
        errorMsg.put("timestamp", LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMsg);
    }
}
