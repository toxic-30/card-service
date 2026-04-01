package com.toxic30.card.exception;

public class ResourceNotFound extends RuntimeException {
    // as runtime exception allows only 1 value in super so we have used string format so that we can pass
    // all 3 values
    public ResourceNotFound(String resourceName, String fieldName, String fieldValue) {
        super(String.format("%s not found with given input data %s : %s",resourceName, fieldName, fieldValue));
    }
}
