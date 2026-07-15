package com.campuslink.service;

import com.campuslink.controller.PostUpdateRequest;
import com.campuslink.domain.Post;
import com.campuslink.exception.PostNotFoundException;
import com.campuslink.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    private Post getPostOrThrow(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
    }

    public Long createPost(String title, String content, int capacity) {

        Post post = new Post(title, content, capacity);
        Post savedPost = postRepository.save(post);
        return savedPost.getId();
    }

    public List<Post> findAllPosts() {
        return postRepository.findAll();
    }
    public Post findPost(Long id) {
        return getPostOrThrow(id);
    }
    @Transactional
    public void updatePost(Long id, String title, String content, int capacity) {
        Post post = getPostOrThrow(id);
        post.Update(title,content,capacity);
    }

    public void deletePost(Long id){
        Post post = getPostOrThrow(id);
        postRepository.delete(post);
    }

    @Transactional
    public void closePost(Long id) {
        Post post = getPostOrThrow(id);
        post.close();

    }

}
