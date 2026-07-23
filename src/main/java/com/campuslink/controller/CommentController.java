package com.campuslink.controller;

import com.campuslink.domain.Member;
import com.campuslink.dto.CommentCreateRequest;
import com.campuslink.dto.CommentResponse;
import com.campuslink.dto.CommentUpdateRequest;
import com.campuslink.dto.MemberCreateRequest;
import com.campuslink.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comments")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public CommentResponse createComment(@Valid @RequestBody CommentCreateRequest request, @AuthenticationPrincipal Member member) {
        return commentService.createComment(request,member);
    }

    @GetMapping("/{id}")
    public CommentResponse findComment(@PathVariable Long id){
        return commentService.findComment(id);
    }

    @PatchMapping("/{id}")
    public CommentResponse updateComment(@PathVariable Long id ,@Valid @RequestBody CommentUpdateRequest request,@AuthenticationPrincipal Member member){
        return commentService.updateComment(id,request,member);
    }

    @DeleteMapping("/{id}")
    public void deleteComment(@PathVariable Long id, @AuthenticationPrincipal Member member){
        commentService.deleteComment(id,member);
    }
}
