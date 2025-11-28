package com.example.socialnetwork.controller;

import com.example.socialnetwork.dto.PostCreateDto;
import com.example.socialnetwork.dto.PostFullDto;
import com.example.socialnetwork.dto.PostPreviewDto;
import com.example.socialnetwork.dto.PostUpdateDto;
import com.example.socialnetwork.service.PostService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public ResponseEntity<PostFullDto> createPost(
            @Valid @RequestBody PostCreateDto postCreateDto
    ) {
        PostFullDto createdPost = postService.createPost(postCreateDto);
        return new ResponseEntity<>(createdPost, HttpStatus.CREATED); // 201 Created
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostFullDto> getPostById(
            @PathVariable("id") String id
    ) {
        PostFullDto post = postService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    @GetMapping
    public ResponseEntity<Page<PostPreviewDto>> getAllPosts(
            @RequestParam(required = false) List<String> tags,
            Pageable pageable
    ) {
        Page<PostPreviewDto> posts;

        if (tags != null && !tags.isEmpty()) {
            posts = postService.getPostsByTags(tags, pageable);
        } else {
            posts = postService.getAllPosts(pageable);
        }

        return ResponseEntity.ok()
                .header("Cache-Control", "max-age=60, must-revalidate")
                .body(posts);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Page<PostPreviewDto>> getPostsByUser(
            @PathVariable("userId") String userId,
            Pageable pageable
    ) {
        Page<PostPreviewDto> posts = postService.getPostsByOwner(userId, pageable);
        return ResponseEntity.ok()
                .header("Cache-Control", "max-age=30, no-transform")
                .body(posts);
    }

    @GetMapping("/tag/{tagName}")
    public ResponseEntity<Page<PostPreviewDto>> getPostsByTag(
            @PathVariable("tagName") String tagName,
            Pageable pageable
    ) {
        Page<PostPreviewDto> posts = postService.getPostsByTag(tagName, pageable);
        return ResponseEntity.ok()
                .header("Cache-Controll", ",max-age=30, no-transform")
                .body(posts);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostFullDto> updatePost(
            @PathVariable("id") String id,
            @Valid @RequestBody PostUpdateDto postUpdateDto
    ) {
        PostFullDto updatedPost = postService.updatePost(id, postUpdateDto);
        return ResponseEntity.ok(updatedPost);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePost(
            @PathVariable("id") String id
    ) {
        String deletedPostId = postService.deletePost(id);
        return ResponseEntity.ok(deletedPostId);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<PostPreviewDto>> searchPosts(
            @RequestParam("text") String text,
            Pageable pageable) {
        Page<PostPreviewDto> posts = postService.searchPosts(text, pageable);
        return ResponseEntity.ok(posts);
    }
}