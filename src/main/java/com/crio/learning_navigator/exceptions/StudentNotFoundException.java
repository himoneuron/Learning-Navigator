package com.crio.learning_navigator.exceptions;

import java.io.IOException;

public class StudentNotFoundException extends IOException{

    public StudentNotFoundException() {

    }

    public StudentNotFoundException(String message) {
        super(message);
    }
}