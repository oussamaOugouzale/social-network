package com.example.socialnetwork.mapper;

import com.example.socialnetwork.dto.UserCreateDto;
import com.example.socialnetwork.dto.UserFullDto;
import com.example.socialnetwork.dto.UserPreviewDto;
import com.example.socialnetwork.dto.UserUpdateDto;
import com.example.socialnetwork.entity.User;

public class UserMapper {

    public static User toEntity(UserCreateDto dto) {
        if (dto == null) return null;

        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setTitle(dto.getTitle());
        user.setPicture(dto.getPicture());
        user.setDateOfBirth(dto.getDateOfBirth());
        user.setPhone(dto.getPhone());
        user.setLocation(dto.getLocation());
        return user;
    }

    public static UserFullDto toFullDto(User entity) {
        if (entity == null) return null;

        UserFullDto dto = new UserFullDto();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setEmail(entity.getEmail());
        dto.setTitle(entity.getTitle());
        dto.setPicture(entity.getPicture());
        dto.setDateOfBirth(entity.getDateOfBirth());
        dto.setPhone(entity.getPhone());
        dto.setLocation(entity.getLocation());
        dto.setRegisterDate(entity.getRegisterDate());
        return dto;
    }


    public static UserPreviewDto toPreviewDto(User entity) {
        if (entity == null) return null;

        UserPreviewDto dto = new UserPreviewDto();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setPicture(entity.getPicture());
        return dto;
    }

    public static void updateEntityFromDto(UserUpdateDto dto, User target) {

        if (dto.getFirstName() != null) {
            target.setFirstName(dto.getFirstName());
        }
        if (dto.getLastName() != null) {
            target.setLastName(dto.getLastName());
        }
        if (dto.getTitle() != null) {
            target.setTitle(dto.getTitle());
        }
        if (dto.getPicture() != null) {
            target.setPicture(dto.getPicture());
        }
        if (dto.getDateOfBirth() != null) {
            target.setDateOfBirth(dto.getDateOfBirth());
        }
        if (dto.getPhone() != null) {
            target.setPhone(dto.getPhone());
        }
        if (dto.getLocation() != null) {
            target.setLocation(dto.getLocation());
        }
    }
}
