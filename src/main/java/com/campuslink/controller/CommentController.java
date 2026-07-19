package com.campuslink.controller;

import com.campuslink.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comments")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public CommentResponse createComment(@Valid @RequestBody CommentCreateRequest request){
        return commentService.createComment(request);
    }

    @GetMapping("/{id}")
    public CommentResponse findComment(@PathVariable Long id){
        return CommentResponse.from(commentService.findComment(id));
    }

    @PatchMapping("/{id}")
    public CommentResponse updateComment(@PathVariable Long id ,@Valid @RequestBody CommentUpdateRequest request){
        return commentService.updateComment(id,request);
    }

    @DeleteMapping("/{id}")
    public void deleteComment(@PathVariable Long id){
        commentService.deleteComment(id);
    }
}
