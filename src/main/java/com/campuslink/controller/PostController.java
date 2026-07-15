package com.campuslink.controller;

import com.campuslink.domain.Post;
import com.campuslink.service.PostService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public Long createPost(@Valid @RequestBody PostCreateRequest request) {
        return postService.createPost(
                request.getTitle(),
                request.getContent(),
                request.getCapacity()
        );
    }

    @GetMapping
    public List<PostResponse> getPosts() {
        return postService.findAllPosts()
                .stream()
                .map(post -> new PostResponse(
                        post.getId(),
                        post.getTitle(),
                        post.getContent(),
                        post.getCapacity(),
                        post.getStatus()
                ))
                .toList();
    }

    @GetMapping("/{id}")
    public PostResponse getPost(@PathVariable Long id) {
        Post post = postService.findPost(id);

        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getCapacity(),
                post.getStatus()
        );
    }
    @PatchMapping("/{id}")
    public void updatePost(@PathVariable Long id,@Valid @RequestBody PostUpdateRequest postUpdateRequest){
        postService.updatePost(
                id,
                postUpdateRequest.getTitle(),
                postUpdateRequest.getContent(),
                postUpdateRequest.getCapacity()
        );

    }
    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id){
        postService.deletePost(id);
    }

    @PatchMapping("/{id}/close")
    public void closePost(@PathVariable Long id){
        postService.closePost(id);
    }


}