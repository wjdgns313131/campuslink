package com.campuslink.repository;

import com.campuslink.domain.Comment;
import com.campuslink.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment,Long> {
    List<Comment> findByPost(Post post);

}
