package com.example.socialnetwork.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CommentCreateDto {

    @NotNull(message = "Le message est obligatoire")
    @Size(min = 2, max = 500, message = "Le commentaire doit faire entre 2 et 500 caractères")
    private String message;

    @NotNull(message = "L'ID du propriétaire (owner) est obligatoire")
    private String owner;

    @NotNull(message = "L'ID du post est obligatoire")
    private String post;
}