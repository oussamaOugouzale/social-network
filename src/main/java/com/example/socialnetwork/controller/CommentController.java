package com.example.socialnetwork.controller;


import com.example.socialnetwork.dto.CommentCreateDto;
import com.example.socialnetwork.dto.CommentFullDto;
import com.example.socialnetwork.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public ResponseEntity<CommentFullDto> createComment(
            @Valid @RequestBody CommentCreateDto commentCreateDto
    ) {
        CommentFullDto createdComment = commentService.createComment(commentCreateDto);
        return new ResponseEntity<>(createdComment, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<CommentFullDto>> getAllComments(
            Pageable pageable
    ) {
        Page<CommentFullDto> comments = commentService.getAllComments(pageable);
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/post/{postId}")
    public ResponseEntity<Page<CommentFullDto>> getCommentsByPost(
            @PathVariable("postId") String postId,
            Pageable pageable
    ) {
        Page<CommentFullDto> comments = commentService.getCommentsByPost(postId, pageable);
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Page<CommentFullDto>> getCommentsByUser(
            @PathVariable("userId") String userId,
            Pageable pageable
    ) {
        Page<CommentFullDto> comments = commentService.getCommentsByUser(userId, pageable);
        return ResponseEntity.ok(comments);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteComment(
            @PathVariable("id") String id
    ) {
        String deletedCommentId = commentService.deleteComment(id);
        return ResponseEntity.ok(deletedCommentId);
    }
}