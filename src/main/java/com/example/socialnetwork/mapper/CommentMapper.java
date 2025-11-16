package com.example.socialnetwork.mapper;


import com.example.socialnetwork.dto.CommentCreateDto;
import com.example.socialnetwork.dto.CommentFullDto;
import com.example.socialnetwork.entity.Comment;

public class CommentMapper {

    public static Comment toEntity(CommentCreateDto dto) {
        if (dto == null) return null;

        Comment comment = new Comment();
        comment.setMessage(dto.getMessage());
        return comment;
    }

    public static CommentFullDto toFullDto(Comment entity) {
        if (entity == null) return null;

        CommentFullDto dto = new CommentFullDto();
        dto.setId(entity.getId());
        dto.setMessage(entity.getMessage());
        dto.setPublishDate(entity.getPublishDate());

        if (entity.getOwner() != null) {
            dto.setOwner(UserMapper.toPreviewDto(entity.getOwner()));
        }

        if (entity.getPost() != null) {
            dto.setPost(entity.getPost().getId());
        }

        return dto;
    }
}