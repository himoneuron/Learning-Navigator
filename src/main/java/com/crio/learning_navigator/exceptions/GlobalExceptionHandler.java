package com.crio.learning_navigator.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Handler for 404 Not Found
    @ExceptionHandler({StudentNotFoundException.class, SubjectNotFoundException.class, ExamNotFoundException.class})
    public ResponseEntity<Object> handleResourceNotFoundException(RuntimeException ex, WebRequest request) {
        Map<String, Object> body = new HashMap<>();
        body.put("message", ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    // Handler for 409 Conflict (for duplicate enrollments)
    @ExceptionHandler(DuplicateEnrollmentException.class)
    public ResponseEntity<Object> handleDuplicateEnrollmentException(DuplicateEnrollmentException ex, WebRequest request) {
        Map<String, Object> body = new HashMap<>();
        body.put("message", ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }
    
    // Handler for 400 Bad Request (e.g., trying to register for an exam without enrolling in the subject)
    @ExceptionHandler(SubjectNotEnrolledException.class)
    public ResponseEntity<Object> handleSubjectNotEnrolledException(SubjectNotEnrolledException ex, WebRequest request) {
        Map<String, Object> body = new HashMap<>();
        body.put("message", ex.getMessage());
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }
}