package com.example.socialnetwork.mapper;

import com.example.socialnetwork.dto.PostCreateDto;
import com.example.socialnetwork.dto.PostFullDto;
import com.example.socialnetwork.dto.PostPreviewDto;
import com.example.socialnetwork.dto.PostUpdateDto;
import com.example.socialnetwork.entity.Post;
import com.example.socialnetwork.entity.Tag;

import java.util.stream.Collectors;

public class PostMapper {

    public static Post toEntity(PostCreateDto dto) {
        if (dto == null) return null;

        Post post = new Post();
        post.setText(dto.getText());
        post.setImage(dto.getImage());
        return post;
    }

    public static PostFullDto toFullDto(Post entity) {
        if (entity == null) return null;

        PostFullDto dto = new PostFullDto();
        dto.setId(entity.getId());
        dto.setText(entity.getText());
        dto.setImage(entity.getImage());
        dto.setLikes(entity.getLikes());
        dto.setLink(entity.getLink());
        dto.setPublishDate(entity.getPublishDate());

        if (entity.getOwner() != null) {
            dto.setOwner(UserMapper.toPreviewDto(entity.getOwner()));
        }

        if (entity.getTags() != null) {
            dto.setTags(entity.getTags().stream()
                    .map(Tag::getName)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    public static PostPreviewDto toPreviewDto(Post entity) {
        if (entity == null) return null;

        PostPreviewDto dto = new PostPreviewDto();
        dto.setId(entity.getId());
        dto.setText(entity.getText());
        dto.setImage(entity.getImage());
        dto.setLikes(entity.getLikes());
        dto.setPublishDate(entity.getPublishDate());

        if (entity.getOwner() != null) {
            dto.setOwner(UserMapper.toPreviewDto(entity.getOwner()));
        }

        if (entity.getTags() != null) {
            dto.setTags(entity.getTags().stream()
                    .map(Tag::getName)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    public static void updateEntityFromDto(PostUpdateDto dto, Post target) {
        if (dto.getText() != null) target.setText(dto.getText());
        if (dto.getImage() != null) target.setImage(dto.getImage());
        if (dto.getLink() != null) target.setLink(dto.getLink());
    }
}