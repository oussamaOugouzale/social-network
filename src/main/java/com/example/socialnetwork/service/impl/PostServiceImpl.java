package com.example.socialnetwork.service.impl;

import com.example.socialnetwork.dto.*;
import com.example.socialnetwork.entity.Post;
import com.example.socialnetwork.entity.Tag;
import com.example.socialnetwork.entity.User;
import com.example.socialnetwork.exception.ResourceNotFoundException;
import com.example.socialnetwork.mapper.PostMapper;
import com.example.socialnetwork.repository.PostRepository;
import com.example.socialnetwork.repository.TagRepository;
import com.example.socialnetwork.repository.UserRepository;
import com.example.socialnetwork.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final TagRepository tagRepository;

    public PostServiceImpl(PostRepository postRepository, UserRepository userRepository, TagRepository tagRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.tagRepository = tagRepository;
    }

    @Override
    @Transactional
    public PostFullDto createPost(PostCreateDto postCreateDto) {
        User owner = userRepository.findById(postCreateDto.getOwner())
                .orElseThrow(() -> new ResourceNotFoundException("error.user.not_found" , postCreateDto.getOwner()));

        Post post = PostMapper.toEntity(postCreateDto);
        post.setOwner(owner);

        if (postCreateDto.getTags() != null) {
            post.setTags(manageTags(postCreateDto.getTags()));
        }

        Post savedPost = postRepository.save(post);
        return PostMapper.toFullDto(savedPost);
    }

    @Override
    @Transactional(readOnly = true)
    public PostFullDto getPostById(String id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("error.post.not_found" , id));
        return PostMapper.toFullDto(post);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostPreviewDto> getAllPosts(Pageable pageable) {
        return postRepository.findAll(pageable).map(PostMapper::toPreviewDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostPreviewDto> getPostsByOwner(String ownerId, Pageable pageable) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("error.user.not_found" ,ownerId));

        return postRepository.findAllByOwner(owner, pageable).map(PostMapper::toPreviewDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostPreviewDto> getPostsByTag(String tagName, Pageable pageable) {
        Tag tag = tagRepository.findByName(tagName)
                .orElseThrow(() -> new ResourceNotFoundException("error.tag.not_found" , tagName));

        return postRepository.findAllByTags(tag, pageable).map(PostMapper::toPreviewDto);
    }

    @Override
    @Transactional
    public PostFullDto updatePost(String id, PostUpdateDto postUpdateDto) {
        Post existingPost = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("error.post.not_found" , id));

        PostMapper.updateEntityFromDto(postUpdateDto, existingPost);

        if (postUpdateDto.getTags() != null) {
            existingPost.setTags(manageTags(postUpdateDto.getTags()));
        }

        Post updatedPost = postRepository.save(existingPost);
        return PostMapper.toFullDto(updatedPost);
    }

    @Override
    @Transactional
    public String deletePost(String id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("error.post.found" , id));

        postRepository.delete(post);
        return post.getId();
    }

    private Set<Tag> manageTags(List<String> tagNames) {
        Set<Tag> tags = new HashSet<>();
        for (String name : tagNames) {
            Tag tag = tagRepository.findByName(name)
                    .orElseGet(() -> {
                        Tag newTag = new Tag();
                        newTag.setName(name);
                        return tagRepository.save(newTag);
                    });
            tags.add(tag);
        }
        return tags;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostPreviewDto> searchPosts(String text, Pageable pageable) {
        return postRepository.findByTextContainingIgnoreCase(text, pageable)
                .map(PostMapper::toPreviewDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostPreviewDto> getPostsByTags(List<String> tags, Pageable pageable) {
        return postRepository.findDistinctByTags_NameIn(tags, pageable)
                .map(PostMapper::toPreviewDto);
    }
}