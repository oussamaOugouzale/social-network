package com.example.socialnetwork.dto;


import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CommentFullDto {
    private String id;
    private String message;
    private LocalDateTime publishDate;

    private UserPreviewDto owner;

    private String post;
}