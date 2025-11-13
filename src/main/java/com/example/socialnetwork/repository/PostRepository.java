package com.example.socialnetwork.repository;

import com.example.socialnetwork.entity.Post;
import com.example.socialnetwork.entity.Tag;
import com.example.socialnetwork.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, String> {

    Page<Post> findAllByOwner(User owner, Pageable pageable);

    Page<Post> findAllByTags(Tag tag, Pageable pageable);
}
