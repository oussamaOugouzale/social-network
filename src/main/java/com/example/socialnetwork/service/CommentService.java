package com.example.socialnetwork.service;


import com.example.socialnetwork.dto.CommentCreateDto;
import com.example.socialnetwork.dto.CommentFullDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CommentService {

    CommentFullDto createComment(CommentCreateDto commentCreateDto);

    Page<CommentFullDto> getAllComments(Pageable pageable);

    Page<CommentFullDto> getCommentsByPost(String postId, Pageable pageable);

    Page<CommentFullDto> getCommentsByUser(String userId, Pageable pageable);

    String deleteComment(String id);
}