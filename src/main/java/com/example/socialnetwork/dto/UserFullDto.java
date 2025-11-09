package com.example.socialnetwork.dto;


import com.example.socialnetwork.entity.Location;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
public class UserFullDto extends RepresentationModel<UserFullDto> {
    private String id;
    private String title;
    private String firstName;
    private String lastName;
    private String email;
    private String dateOfBirth;
    private LocalDateTime registerDate;
    private String phone;
    private String picture;
    private Location location;
}