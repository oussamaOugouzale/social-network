package com.example.socialnetwork.dto;

import com.example.socialnetwork.entity.Location;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateDto {

    @Size(min = 2, max = 50)
    private String firstName;

    @Size(min = 2, max = 50)
    private String lastName;

    private String title;
    private String picture;
    private String dateOfBirth;
    private String phone;
    private Location location;
}