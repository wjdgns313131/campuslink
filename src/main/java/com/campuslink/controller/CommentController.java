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
}
