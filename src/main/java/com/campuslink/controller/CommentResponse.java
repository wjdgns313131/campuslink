package com.campuslink.controller;

import com.campuslink.domain.Comment;

public class CommentResponse {
    private Long commentId;
    private String content;
    private String memberName;

    public CommentResponse(Long commentId, String content, String memberName) {
        this.commentId = commentId;
        this.content = content;
        this.memberName = memberName;

    }

    public static CommentResponse from(Comment comment){
        return new CommentResponse(
                comment.getId(),
                comment.getContent(),
                comment.getMember().getName()
        );
    }

    public Long getCommentId() {
        return commentId;
    }

    public String getContent() {
        return content;
    }

    public String getMemberName() {
        return memberName;
    }
}
