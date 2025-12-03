package com.gwyne.StudentEval.exceptions;

import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceAlreadyExistException;
import com.gwyne.StudentEval.exceptions.controllerExceptions.ResourceNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalControllerExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ControllerExceptionResponse> handleResourceNotFoundException(ResourceNotFoundException ex){
        ControllerExceptionResponse res = new ControllerExceptionResponse(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ResourceAlreadyExistException.class)
    public ResponseEntity<ControllerExceptionResponse> handleResourceAlreadyExistException(ResourceAlreadyExistException ex){
        ControllerExceptionResponse res = new ControllerExceptionResponse(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(res, HttpStatus.CONFLICT);
    }

//    @ExceptionHandler(DataIntegrityViolationException.class)
//    public ResponseEntity<ControllerExceptionResponse> handleConstraintViolatedException(DataIntegrityException ex){
//        ControllerExceptionResponse res = new ControllerExceptionResponse(
//                HttpStatus.NOT_ACCEPTABLE,
//                ex.get,
//                LocalDateTime.now()
//        );
//        return new ResponseEntity<>(res, HttpStatus.NOT_ACCEPTABLE);
//    }
}
