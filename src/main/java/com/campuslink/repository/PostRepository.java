package com.campuslink.repository;

import com.campuslink.domain.Post;
import com.campuslink.domain.PostStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post,Long> {
    List<Post> findByTitleContaining(String keyword);
    List<Post> findByStatus(PostStatus status);
    List<Post> findByTitleContainingAndStatus(String keyword, PostStatus status);
}
