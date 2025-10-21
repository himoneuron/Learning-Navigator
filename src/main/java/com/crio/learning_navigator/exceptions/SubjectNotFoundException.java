package com.crio.learning_navigator.exceptions;

import java.io.IOException;

public class SubjectNotFoundException extends IOException{
    
    public SubjectNotFoundException() {

    }

    public SubjectNotFoundException(String message) {
        super(message);
    }
}