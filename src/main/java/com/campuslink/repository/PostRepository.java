package com.campuslink.repository;

import com.campuslink.domain.Post;
import com.campuslink.domain.PostStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post,Long> {
    Page<Post> findByTitleContaining(String keyword, Pageable pageable);
    Page<Post> findByStatus(PostStatus status, Pageable pageable);
    Page<Post> findByTitleContainingAndStatus(String keyword, PostStatus status, Pageable pageable);
}
