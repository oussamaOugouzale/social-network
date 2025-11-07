package com.example.socialnetwork.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ResourceAlreadyExistsException extends RuntimeException {

    private final Object[] args;

    public ResourceAlreadyExistsException(String key, Object... args) {
        super(key);
        this.args = args;
    }

    public Object[] getArgs() {
        return args;
    }
}