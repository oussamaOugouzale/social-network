package com.example.socialnetwork.service;

import com.example.socialnetwork.dto.PostCreateDto;
import com.example.socialnetwork.dto.PostFullDto;
import com.example.socialnetwork.dto.PostPreviewDto;
import com.example.socialnetwork.dto.PostUpdateDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PostService {

    PostFullDto createPost(PostCreateDto postCreateDto);

    PostFullDto getPostById(String id);

    Page<PostPreviewDto> getAllPosts(Pageable pageable);

    Page<PostPreviewDto> getPostsByOwner(String ownerId, Pageable pageable);

    Page<PostPreviewDto> getPostsByTag(String tagName, Pageable pageable);

    PostFullDto updatePost(String id, PostUpdateDto postUpdateDto);

    String deletePost(String id);

    Page<PostPreviewDto> searchPosts(String text, Pageable pageable);

    Page<PostPreviewDto> getPostsByTags(List<String> tags, Pageable pageable);
}