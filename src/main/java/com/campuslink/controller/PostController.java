package com.campuslink.controller;

import com.campuslink.domain.Member;
import com.campuslink.domain.PostStatus;
import com.campuslink.dto.*;
import com.campuslink.service.CommentService;
import com.campuslink.service.PostService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;
    private final CommentService commentService;

    public PostController(PostService postService, CommentService commentService) {
        this.postService = postService;
        this.commentService = commentService;
    }

    @PostMapping
    public PostSummaryResponse createPost(@Valid @RequestBody PostCreateRequest request, @AuthenticationPrincipal Member member) {
        return postService.createPost(request,member);
    }

    @GetMapping
    public PageResponse<PostSummaryResponse> getPosts(Pageable pageable) {
        return postService.findAllPosts(pageable);
    }

    @GetMapping("/{id}")
    public PostResponse getPost(@PathVariable Long id) {
        return postService.findPost(id);
    }


    @PatchMapping("/{id}")
    public void updatePost(@PathVariable Long id,@Valid @RequestBody PostUpdateRequest postUpdateRequest,@AuthenticationPrincipal Member member){
        postService.updatePost(id,postUpdateRequest,member);

    }
    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id ,@AuthenticationPrincipal Member member)
    {
        postService.deletePost(id,member);
    }

    @PatchMapping("/{id}/close")
    public void closePost(@PathVariable Long id, @AuthenticationPrincipal Member member){
        postService.closePost(id,member);
    }

    @GetMapping("/search")
    public PageResponse<PostSummaryResponse> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) PostStatus status,
            @PageableDefault(size = 10, sort = "id") Pageable pageable
    ) {

        if (keyword != null && status != null) {
            return postService.searchByTitleAndStatus(keyword, status,pageable);
        }

        if (keyword != null) {
            return postService.searchByTitle(keyword,pageable);
        }

        if (status != null) {
            return postService.searchByStatus(status,pageable);
        }

        throw new IllegalArgumentException("검색 조건을 입력하세요.");
    }

}