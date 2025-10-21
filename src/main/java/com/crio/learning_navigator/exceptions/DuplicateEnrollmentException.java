package com.crio.learning_navigator.exceptions;

/**
 * Custom exception for handling cases where a student is already enrolled
 * in a subject or an exam.
 */
public class DuplicateEnrollmentException extends RuntimeException {

    public DuplicateEnrollmentException(String message) {
        super(message);
    }
}