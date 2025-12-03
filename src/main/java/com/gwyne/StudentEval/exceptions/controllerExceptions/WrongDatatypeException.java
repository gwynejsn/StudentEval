package com.gwyne.StudentEval.exceptions.controllerExceptions;

public class WrongDatatypeException extends RuntimeException {
    public WrongDatatypeException(String message) {
        super(message);
    }
}
