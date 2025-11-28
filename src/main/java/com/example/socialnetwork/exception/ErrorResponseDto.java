package com.example.socialnetwork.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.example.socialnetwork.config.LocalizedDateSerializer;

@Data
@AllArgsConstructor
public class ErrorResponseDto {
    @JsonSerialize(using = LocalizedDateSerializer.class)
    private LocalDateTime timestamp;

    private int status;
    private String error;
    private String message;
    private String path;
}