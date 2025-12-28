package com.edu.abc_it_solution.exception;

import java.util.List;

import lombok.Getter;

@Getter
public class CustomValidationException extends RuntimeException {
    private final List<String> errors;

    public CustomValidationException(String message, List<String> errors) {
        super(message);
        this.errors = errors;
    }
}
