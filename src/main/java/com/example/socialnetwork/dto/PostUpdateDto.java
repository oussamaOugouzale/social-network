package com.example.socialnetwork.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.List;

@Data
public class PostUpdateDto {

    @Size(min = 6, max = 1000)
    private String text;

    private String image;
    private String link;
    private List<String> tags;
}