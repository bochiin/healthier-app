package com.oshiri.healthier.domain.exceptions;

public class ValidationException extends Exception{

    public ValidationException(String errorMessage) {
        super(errorMessage);
    }

}
