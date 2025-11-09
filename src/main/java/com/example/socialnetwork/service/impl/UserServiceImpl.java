package com.example.socialnetwork.service.impl;

import com.example.socialnetwork.dto.UserCreateDto;
import com.example.socialnetwork.dto.UserFullDto;
import com.example.socialnetwork.dto.UserPreviewDto;
import com.example.socialnetwork.dto.UserUpdateDto;
import com.example.socialnetwork.entity.User;
import com.example.socialnetwork.exception.ResourceAlreadyExistsException;
import com.example.socialnetwork.exception.ResourceNotFoundException;
import com.example.socialnetwork.mapper.UserMapper;
import com.example.socialnetwork.repository.UserRepository;
import com.example.socialnetwork.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public UserFullDto createUser(UserCreateDto userCreateDto) {
        userRepository.findByEmail(userCreateDto.getEmail())
                .ifPresent(user -> {
                    throw new ResourceAlreadyExistsException("error.email.taken", userCreateDto.getEmail());
                });

        User userToSave = UserMapper.toEntity(userCreateDto);
        User savedUser = userRepository.save(userToSave);
        return UserMapper.toFullDto(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserFullDto getUserById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("error.user.not_found" , id));
        return UserMapper.toFullDto(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserPreviewDto> getAllUsers(Pageable pageable) {
        Page<User> userPage = userRepository.findAll(pageable);
        return userPage.map(UserMapper::toPreviewDto);
    }

    @Override
    @Transactional
    public UserFullDto updateUser(String id, UserUpdateDto userUpdateDto) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("error.user.not_found", id));

        UserMapper.updateEntityFromDto(userUpdateDto, existingUser);

        User updatedUser = userRepository.save(existingUser);

        return UserMapper.toFullDto(updatedUser);
    }

    @Override
    @Transactional
    public String deleteUser(String id) {
        User userToDelete = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("error.user.not_found", id));

        userRepository.delete(userToDelete);

        return userToDelete.getId();
    }
}
