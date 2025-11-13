package com.example.socialnetwork.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PostFullDto {
    private String id;
    private String text;
    private String image;
    private int likes;
    private String link;
    private List<String> tags;
    private LocalDateTime publishDate;

    private UserPreviewDto owner;
}