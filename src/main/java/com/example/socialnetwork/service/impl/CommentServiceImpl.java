package com.example.socialnetwork.service.impl;


import com.example.socialnetwork.dto.CommentCreateDto;
import com.example.socialnetwork.dto.CommentFullDto;
import com.example.socialnetwork.entity.Comment;
import com.example.socialnetwork.entity.Post;
import com.example.socialnetwork.entity.User;
import com.example.socialnetwork.exception.ResourceNotFoundException;
import com.example.socialnetwork.mapper.CommentMapper;
import com.example.socialnetwork.repository.CommentRepository;
import com.example.socialnetwork.repository.PostRepository;
import com.example.socialnetwork.repository.UserRepository;
import com.example.socialnetwork.service.CommentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public CommentServiceImpl(CommentRepository commentRepository,
                              UserRepository userRepository,
                              PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Override
    @Transactional
    public CommentFullDto createComment(CommentCreateDto dto) {
        User owner = userRepository.findById(dto.getOwner())
                .orElseThrow(() -> new ResourceNotFoundException("error.user.not_found" ,dto.getOwner()));

        Post post = postRepository.findById(dto.getPost())
                .orElseThrow(() -> new ResourceNotFoundException("error.post.not_found" , dto.getPost()));

        Comment comment = CommentMapper.toEntity(dto);
        comment.setOwner(owner);
        comment.setPost(post);

        Comment savedComment = commentRepository.save(comment);
        return CommentMapper.toFullDto(savedComment);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CommentFullDto> getAllComments(Pageable pageable) {
        return commentRepository.findAll(pageable).map(CommentMapper::toFullDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CommentFullDto> getCommentsByPost(String postId, Pageable pageable) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("error.post.not_found" ,postId));

        return commentRepository.findAllByPost(post, pageable).map(CommentMapper::toFullDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CommentFullDto> getCommentsByUser(String userId, Pageable pageable) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("error.user.not_found" ,userId));

        return commentRepository.findAllByOwner(user, pageable).map(CommentMapper::toFullDto);
    }

    @Override
    @Transactional
    public String deleteComment(String id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("error.comment.not_found" + id));

        commentRepository.delete(comment);
        return comment.getId();
    }
}