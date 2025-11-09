package com.example.socialnetwork.controller;

import com.example.socialnetwork.dto.UserCreateDto;
import com.example.socialnetwork.dto.UserFullDto;
import com.example.socialnetwork.dto.UserPreviewDto;
import com.example.socialnetwork.dto.UserUpdateDto;
import com.example.socialnetwork.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserFullDto> createUser(@Valid @RequestBody UserCreateDto userCreateDto) {
        UserFullDto createdUser = userService.createUser(userCreateDto);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserFullDto> getUserById(@PathVariable("id") String id) {
        UserFullDto user = userService.getUserById(id);


        user.add(linkTo(methodOn(UserController.class).getUserById(id)).withSelfRel());

        user.add(linkTo(methodOn(UserController.class).getAllUsers(null)).withRel("users"));

        user.add(linkTo(methodOn(PostController.class).getPostsByUser(id, null)).withRel("posts"));

        user.add(linkTo(methodOn(CommentController.class).getCommentsByUser(id, null)).withRel("comments"));

        return ResponseEntity.ok()
                .header("Cache-Control", "max-age=60, must-revalidate")
                .body(user);
    }

    @GetMapping
    public ResponseEntity<Page<UserPreviewDto>> getAllUsers(Pageable pageable) {
        Page<UserPreviewDto> users = userService.getAllUsers(pageable);

        return ResponseEntity.ok()
                .header("Cache-Control", "max-age=60, must-revalidate")
                .body(users);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserFullDto> updateUser(
            @PathVariable("id") String id,
            @Valid @RequestBody UserUpdateDto userUpdateDto
    ) {
        UserFullDto updatedUser = userService.updateUser(id, userUpdateDto);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable("id") String id
    ) {
        String deletedUserId = userService.deleteUser(id);
        return ResponseEntity.ok(deletedUserId);
    }
}