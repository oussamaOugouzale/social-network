package com.example.socialnetwork.dto;

import com.example.socialnetwork.entity.Location;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserCreateDto {

    @NotNull(message = "Le prénom est obligatoire")
    @Size(min = 2, max = 50)
    private String firstName;

    @NotNull(message = "Le nom est obligatoire")
    @Size(min = 2, max = 50)
    private String lastName;

    @NotNull(message = "L'email est obligatoire")
    @Email(message = "Format d'email invalide")
    private String email;

    private String title;
    private String picture;
    private String dateOfBirth;
    private String phone;
    private Location location;
}