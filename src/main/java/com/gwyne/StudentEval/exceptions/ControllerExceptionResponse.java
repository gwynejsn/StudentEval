package com.gwyne.StudentEval.exceptions;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public record ControllerExceptionResponse(HttpStatus status, String error, LocalDateTime timestamp) {
}
