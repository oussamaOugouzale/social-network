package com.example.socialnetwork.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.List;

@Data
public class PostCreateDto {

    @NotNull(message = "Le texte est obligatoire")
    @Size(min = 6, max = 1000, message = "Le texte doit faire entre 6 et 1000 caractères")
    private String text;

    private String image;

    private List<String> tags;

    @NotNull(message = "L'ID du propriétaire (owner) est obligatoire")
    private String owner;
}