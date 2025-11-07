package com.example.socialnetwork.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    private final Object[] args;

    public ResourceNotFoundException(String key, Object... args) {
        super(key);
        this.args = args;
    }

    public Object[] getArgs() {
        return args;
    }
}