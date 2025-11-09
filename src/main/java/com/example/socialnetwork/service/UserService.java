package com.example.socialnetwork.service;

import com.example.socialnetwork.dto.UserCreateDto;
import com.example.socialnetwork.dto.UserFullDto;
import com.example.socialnetwork.dto.UserPreviewDto;
import com.example.socialnetwork.dto.UserUpdateDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    UserFullDto createUser(UserCreateDto userCreateDto);

    UserFullDto getUserById(String id);

    Page<UserPreviewDto> getAllUsers(Pageable pageable);

    UserFullDto updateUser(String id, UserUpdateDto userUpdateDto);

    String deleteUser(String id);
}
